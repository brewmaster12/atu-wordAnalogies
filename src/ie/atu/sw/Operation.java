package ie.atu.sw;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.StructuredTaskScope;

public class Operation {
	private SimilarityMetric metric;
	private int n;
	private Map<String, double[]> embeddings;
	
	/**
	 * Constructor to instantiate a new operation; take in the
	 * embeddings, similarity metric, and number of printed similar words
	 * and sets them to the instantiation.
	 * 
	 * O(1) - simple variable assignments
	 * 
	 * @param embeddings - map of word-vector pairs
	 * @param metric - similarity metric chosen by user (Dot Product, Euclidean, Cosine)
	 * @param n - number of similar words to write to output file
	 */
	public Operation(Map<String, double[]> embeddings, SimilarityMetric metric, int n) {
		this.embeddings = embeddings;
		this.metric = metric;
		this.n = n;
	}
	
	/**
	 * Performs the operation and produces a resulting vector,
	 * which is then passed into findClosest() to produce
	 * a map of each words similarity score
	 * 
	 * O(n) - n is length of operation; loops through it linearly
	 * 
	 * @param operation 
	 * @return scores via findClosest()
	 * @throws Throwable
	 */
	public Map<Double, String> operate(String operation) throws Throwable {
		// Parse user input
		String[] parsed = parse(operation);
		
		// Clone the first word's vector as the starting point for the result
		double[] resultingVector = embeddings.get(parsed[0]).clone();
		
		// Loop through the parsed operation
		for (int i = 1; i < parsed.length - 1; i += 2) {
			String operator = parsed[i]; // Every second element is an operator
			String word = parsed[i + 1]; // Every first element is a word
			double[] vector = embeddings.get(word); // Get word's vector from embeddings
			
		    for (int j = 0; j < vector.length; j++) {
		    		switch (operator) { // Perform the operations
		    			case "+" -> resultingVector[j] = Calculator.add(resultingVector[j], vector[j]);
			    		case "-" -> resultingVector[j] = Calculator.subtract(resultingVector[j], vector[j]);
			    		case "*" -> resultingVector[j] = Calculator.multiply(resultingVector[j], vector[j]);
			    		case "/" -> resultingVector[j] = Calculator.divide(resultingVector[j], vector[j]);
		    		}
		    }
		}
		// Now find the closest words to resultingVector
	    return findClosest(resultingVector);
	}

	/**
	 * Uses the similarity metric to score every word in the embeddings
	 * against the resulting vector from the operation.
	 * Uses a virtual thread per word.
	 * 
	 * O(n) - n is number of words in embeddings from file; loops through
	 * them linearly
	 * 
	 * @param resultingVector from the operation
	 * @return map of scores for each word
	 * @throws Throwable
	 */
	@SuppressWarnings("preview")
	private Map<Double, String> findClosest(double[] resultingVector) throws Throwable {

		// Create map to store scores for each word
		// Comparator.reverseOrder() puts highest score first
		Map<Double, String> scores = new ConcurrentSkipListMap<>(Comparator.reverseOrder());        
		
		// Use virtual threads for each word
		try (var scope = StructuredTaskScope.open()) {
			for (Map.Entry<String, double[]> entry : embeddings.entrySet()) {
		        	scope.fork(() -> {
					// Pass both vectors into algo to get the score
			    		double score = metric.getSimilarityScore(entry.getValue(), resultingVector);
			    		// Store the key and its score
			    		// Reverse order so the map orders them by score
			    		scores.put(score, entry.getKey());
			    		return null;
		        	});
	        }
			scope.join();
		}
		return scores;
	}

	/**
	 * Parses the user-inputted operation as a raw string.
	 * Splits it into an array of word-operator elements.
	 * 
	 * O(n) - n is length of user inputted operation
	 * 
	 * @param operation as raw string, from user
	 * @return the parsed operation as a string array
	 */
	private String[] parse(String operation) {
		// Parse "operation" into an array
		// Splits on +, -, *, and /, while keeping them as elements
		String[] parsed = operation.trim().split("\\s*(?=[+\\-*/])|(?<=[+\\-*/])\\s*|\\s+");
		// Clears any remaining spaces
		parsed = Arrays.stream(parsed).filter(s -> !s.isEmpty()).toArray(String[]::new);
		// Make all words lower case
		for (int i = 0; i < parsed.length; i++) {
		    parsed[i] = parsed[i].toLowerCase();
		}
		return parsed;
	}
	
}

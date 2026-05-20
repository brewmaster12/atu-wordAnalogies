package ie.atu.sw;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.StructuredTaskScope;

public class FileParser {
	
	/**
	 * Parses a text file line by line into a map "embeddings",
	 * send into process(); uses a virtual thread per line.
	 * 
	 * O(n) - n is length of list of words in embeddings file;
	 * loops through the file linearly
	 * 
	 * @param file e.g. "./embeddings.txt"
	 * @return map of embeddings parsed from inputted file
	 * @throws Throwable
	 */
	@SuppressWarnings("preview")
	public Map<String, double[]> parse(String file) throws Throwable {
		
		Map<String, double[]> embeddings = new ConcurrentSkipListMap<>();
		
		// Virtual threads
		try (var scope = StructuredTaskScope.open()) {
			Files.lines(Paths.get(file)).forEach(line -> { // Virtual thread for each line
				scope.fork(() -> {
					process(embeddings, line);
					return null;
				});
			});
			scope.join();
		}
		return embeddings;
	}
	
	/**
	 * Processes each line into a word and associating vector,
	 * adds to embeddings map.
	 * 
	 * O(n) - loops through segments of each line linearly
	 * 
	 * @param embeddings map read from input file
	 * @param line - each one in the file
	 */
	private static void process(Map<String, double[]> embeddings, String line) {
		String[] parts = line.split("\\s*,\\s*"); // Splits into parts on commas
		String word = parts[0]; // The first part is the word
		double[] vector = new double[parts.length - 1]; // The rest is the vector
		for (int i = 1; i < parts.length; i++) {
			vector[i - 1] = Double.parseDouble(parts[i]);
		}
		embeddings.put(word, vector); // Adds each to the "embeddings" map
	}
}

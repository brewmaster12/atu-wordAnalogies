package ie.atu.sw;

import java.util.Map;

/**
 * Runner for Word Analogies application
 * 
 * <p>Holds all user configuration settings (embeddings file path, operation
 * string, output file path, result count, similarity metric) and 
 * coordinates all three process stages: file parsing, vector arithmetic,
 * and output writing.</p>
 * 
 * @author Sean Guildea
 * @version 1.0
 * @see Menu
 * @see FileParser
 * @see Operation
 * @see Writer
 */
public class Runner {
	/** Path to the word embeddings file */
	private String inputFilePath;
	/** Operation inputted by user stored as raw string, to be parsed later */
	private String operation;
	/** Path for the output file; default "./out.txt" */
	private String output = "./out.txt";
	/** Number of top-scoring similar words to print; default = 10 */
	private int n = 10;
	/** 
	 * Similarity metric to score words
	 * Options: Det Product, Euclidean Distance, Cosine Distance (default)
	 */
	private SimilarityMetric metric = new CosineDistance();

	/**
	 * Main method
	 * 
	 * <p>Displays the menu, collects user settings interactively, 
	 * then runs the application. Uses a platform thread to animate 
	 * the progress meter concurrently with the main process.</p>
	 * 
	 * @param args
	 * @throws Throwable
	 */
	public static void main(String[] args) throws Throwable {
		Runner runner = new Runner();
		// Activate menu
		Menu menu = new Menu(runner);
		menu.printHeader();
		menu.printMenu();
		// Use thread for progress meter
		Thread progress = Thread.ofPlatform().start(() -> {
	        try { menu.progressMeter(); } catch (Exception e) {}
	    });
		// Run program
		runner.run();
		// Close thread
		progress.join();
	}
	/**
	 * Executes 3 stage process: parse input file, perform operation, write to file
	 * 
	 * O(n) - where n is the length of the list of embeddings: application loops 
	 * through it twice: once to parse the file and once for the scoring
	 * 
	 * @throws Throwable
	 */
	private void run() throws Throwable {
		FileParser fp = new FileParser(); // Parse input file first to get embeddings
	    Map<String, double[]> embeddings = fp.parse(inputFilePath);
	      
	    Operation op = new Operation(embeddings, metric, n); // Send all info to perform operation
	    Map<Double, String> scores = op.operate(operation);
	      
	    // Write result to output file
	    Writer.writeToOutput(scores, n, output);
	}
	
	// Setters from menu inputs
	
	/**
	 * Sets the input file path
	 * 
	 * O(1) - simple variable assignment
	 * @param path
	 */
	public void setPath(String path) {
		this.inputFilePath = path;
	}
	
	/**
	 * Sets the input operation as a raw string
	 * 
	 * O(1) - simple variable assignment
	 * @param path
	 */
	public void setOperation(String inputOperation) {
		this.operation = inputOperation;
	}
	
	/**
	 * Sets the user-specified output
	 * 
	 * O(1) - simple variable assignment
	 * @param path
	 */
	public void setOutput(String outputFileName) {
		this.output = outputFileName;
	}
	
	/**
	 * Sets the number of top-scoring similar words to print
	 * 
	 * O(1) - simple variable assignment
	 * @param path
	 */
	public void setN(int number) {
		this.n = number;
	}
	
	/**
	 * Sets user-specified similarity metric to use
	 * 
	 * O(1) - simple variable assignment
	 * @param path
	 */
	public void setMetric(int choice) {
		switch (choice) {
		case 1 -> this.metric = new DotProduct();
		case 2 -> this.metric = new EuclideanDistance();
		case 3 -> this.metric = new CosineDistance();
		}
	}
	
}

package ie.atu.sw;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Map;

public class Writer {

	/**
	 * Writes the highest-scoring words and their scores to a file
	 * 
	 * O(n) - n is the number of user-specified words from the scores map to print
	 * 
	 * @param scores - map each words similarity score
	 * @param n - number of top-scoring similar words to print
	 * @param outputFileName specified by user
	 * @throws Exception
	 */
	public static void writeToOutput(Map<Double, String> scores, int n,  String outputFileName) throws Exception {
		
		BufferedWriter wr = new BufferedWriter(new FileWriter(outputFileName));
		
		// Print top n
		int count = 0;
	    for (Map.Entry<Double, String> entry : scores.entrySet()) {
	        if (count++ >= n) break;
	        //String line = String.format("%d. %s: %.4f%n", count, entry.getValue(), entry.getKey());
	        String line = count + ". " + entry.getValue() + " = " + String.format("%.4f", entry.getKey());
	        wr.write(line);
	        wr.newLine();
	    }
	    wr.close();
	}
}

package ie.atu.sw;

public class DotProduct implements SimilarityMetric {	
	
	/**
	 * Dot product = the sum of multiplied elements between two vectors
	 * 
	 * O(n) - n is length of the vectors, which it loops through linearly
	 * 
	 * @param embeddingVector - each one per word in the embeddings
	 * @param resultVector - the result of the user-inputted operation
	 * @return dotProduct between the two vectors
	 */
	@Override
	public double getSimilarityScore(double[] embeddingVector, double[] resultVector) {
    		double dotProduct = 0.0;
    		// For each element in the vectors ...
        for (int i = 0; i < resultVector.length; i++) {
        		// Multiply the values and sum
            dotProduct += embeddingVector[i] * resultVector[i];
        }
        return dotProduct;
	}
}

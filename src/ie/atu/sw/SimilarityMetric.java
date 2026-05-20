package ie.atu.sw;

public interface SimilarityMetric {
	/**
	 * Interface method for the similarity metric algorithms
	 * 
	 * All algorithms used are O(n)
	 * 
	 * @param embeddingVector - each one per word in the embeddings
	 * @param resultVector - the result of the user-inputted operation
	 * @return similarity score by metric between the two vectors
	 */
	double getSimilarityScore(double[] embeddingVector, double[] resultVector);
}

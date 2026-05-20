package ie.atu.sw;

public class EuclideanDistance implements SimilarityMetric {
	
	/**
	 * Euclidean distance = square root of the sum of the squared differences between two vectors
	 * 
	 * O(n) - n is length of the vectors, which it loops through linearly
	 * 
	 * @param embeddingVector - each one per word in the embeddings
	 * @param resultVector - the result of the user-inputted operation
	 * @return euclideanDistance between the two vectors
	 */
	@Override
	public double getSimilarityScore(double[] embeddingVector, double[] resultVector) {
		double sum = 0.0;
		for (int i = 0; i < resultVector.length; i++) {
    			double difference = embeddingVector[i] - resultVector[i];
    			double square = difference * difference;
    			sum += square;
		}
		double euclideanDistance = Math.sqrt(sum);
		// The above gets the literal *distance* rather than the similarity, 
		// so it must be negated:
		return -euclideanDistance;
	}

}

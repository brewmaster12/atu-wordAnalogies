package ie.atu.sw;

public class CosineDistance implements SimilarityMetric {

	/**
	 * Cosine distance = dot product divided by the product of the magnitudes of the vectors
	 * 
	 * O(n) - n is length of the vectors, which it loops through linearly
	 * 
	 * @param embeddingVector - each one per word in the embeddings
	 * @param resultVector - the result of the user-inputted operation
	 * @return cosineDistance between the two vectors
	 */
	@Override
	public double getSimilarityScore(double[] embeddingVector, double[] resultVector) {
		// Get dot product
		SimilarityMetric dp = new DotProduct();
        double dotProduct = dp.getSimilarityScore(embeddingVector, resultVector);
		// Get magnitudes
		double vec1Magnitude = 0.0;
		double vec2Magnitude = 0.0;
	    for (int i = 0; i < resultVector.length; i++) {
	    		vec1Magnitude += embeddingVector[i] * embeddingVector[i];
	    		vec2Magnitude += resultVector[i] * resultVector[i];
	    }
    		double total = vec1Magnitude * vec2Magnitude;
    		double squareRoot = Math.sqrt(total);
    		// Get cosine distance
    		double cosineDistance = dotProduct / squareRoot;
	    
	    return cosineDistance;
	}

}

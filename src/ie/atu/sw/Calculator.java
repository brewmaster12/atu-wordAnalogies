package ie.atu.sw;

public class Calculator {
	
	static double add(double vector1, double vector2) {
		return vector1 + vector2;
	}
	
	static double subtract(double vector1, double vector2) {
		return vector1 - vector2;
	}
	
	static double multiply(double vector1, double vector2) {
		return vector1 * vector2;
	}
	
	static double divide(double vector1, double vector2) {
		// Protect against divide by zero
		return (vector2 != 0.0) ? vector1 / vector2 : 0.0;
	}
}


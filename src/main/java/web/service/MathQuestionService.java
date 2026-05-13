package web.service;

public class MathQuestionService {

	/**
	 * Calculate Q1 result.
	 * @param number1
	 * @param number2
	 * @return
	 */
	public static Double q1Addition(String number1, String number2) {
		if (isInvalid(number1) || isInvalid(number2)) {
			return null;
		}
		return Double.valueOf(number1) + Double.valueOf(number2);
	}
	
	/**
	 * Calculate Q2 result.
	 * @param number1
	 * @param number2
	 * @return
	 */
	public static Double q2Subtraction(String number1, String number2) {
		if (isInvalid(number1) || isInvalid(number2)) {
			return null;
		}
		return Double.valueOf(number1) - Double.valueOf(number2);
	}

	public static Double q3Multiplication(String number1, String number2) {
		if (isInvalid(number1) || isInvalid(number2)) {
			return null;
		}
		return Double.valueOf(number1) * Double.valueOf(number2);
	}

	private static boolean isInvalid(String value) {
		if (value == null || value.trim().isEmpty()) {
			return true;
		}

		try {
			Double.valueOf(value);
			return false;
		} catch (NumberFormatException e) {
			return true;
		}
	}
}

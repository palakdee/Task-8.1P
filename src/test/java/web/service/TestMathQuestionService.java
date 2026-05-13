package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testQ1AdditionCorrectValues() {
		Assert.assertEquals(5.0, MathQuestionService.q1Addition("2", "3"), 0.01);
	}

	@Test
	public void testQ1AdditionWithDecimalValues() {
		Assert.assertEquals(5.5, MathQuestionService.q1Addition("2.5", "3"), 0.01);
	}

	@Test
	public void testQ1AdditionNumber1Empty() {
		Assert.assertNull(MathQuestionService.q1Addition("", "3"));
	}

	@Test
	public void testQ1AdditionNumber2Empty() {
		Assert.assertNull(MathQuestionService.q1Addition("3", ""));
	}

	@Test
	public void testQ1AdditionInvalidTextInput() {
		Assert.assertNull(MathQuestionService.q1Addition("abc", "3"));
	}

	@Test
	public void testQ2SubtractionCorrectValues() {
		Assert.assertEquals(2.0, MathQuestionService.q2Subtraction("5", "3"), 0.01);
	}

	@Test
	public void testQ2SubtractionNegativeResult() {
		Assert.assertEquals(-2.0, MathQuestionService.q2Subtraction("3", "5"), 0.01);
	}

	@Test
	public void testQ2SubtractionEmptyInput() {
		Assert.assertNull(MathQuestionService.q2Subtraction("", "5"));
	}

	@Test
	public void testQ3MultiplicationCorrectValues() {
		Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("3", "4"), 0.01);
	}

	@Test
	public void testQ3MultiplicationWithZero() {
		Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("0", "4"), 0.01);
	}

	@Test
	public void testQ3MultiplicationEmptyInput() {
		Assert.assertNull(MathQuestionService.q3Multiplication("", "4"));
	}

	@Test
	public void testQ3MultiplicationInvalidInput() {
		Assert.assertNull(MathQuestionService.q3Multiplication("abc", "4"));
	}
}
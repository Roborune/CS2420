package assign06;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class for PostfixCalculator
 * 
 * @author Roanan Hammons
 * @version 2025-06-19
 */
class PostfixCalculatorTest {

	@Test
	public void testThrowsError() {
	assertThrows(IllegalArgumentException.class, () -> PostfixCalculator.evaluate("5 5 - 5"));
	}

	@Test
	public void testOneNumber() {
	assertEquals(7.5, PostfixCalculator.evaluate("7.5"));
	}

	@Test
	public void testAdd() {
	assertEquals(10.0, PostfixCalculator.evaluate("5 5 +"));
	}

	@Test
	public void testSubtract() {
	assertEquals(0.0, PostfixCalculator.evaluate("10 10 -"));
	}

	@Test
	public void testMultiplication() {
	assertEquals(10.0, PostfixCalculator.evaluate("2.5 4 *"));
	}

	@Test
	public void testEasyDivision() {
	assertEquals(2.0, PostfixCalculator.evaluate("10 5 /"));
	}

	@Test
	public void testComplexEquasion() {
	// ( 5 - (4 * 5) ) / 3
	assertEquals(5.0, PostfixCalculator.evaluate("5 4 5 * - -3 /"));
	}

	@Test
	public void testNegative() {
	assertEquals(-25, PostfixCalculator.evaluate("-5 5 *"));
	}

	@Test
	public void testDecimal() {
	assertEquals(8.88, PostfixCalculator.evaluate(" 8 1.11 *"));
	}

}

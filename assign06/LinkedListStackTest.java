package assign06;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for LinkedListStack
 * 
 * @author Roanan Hammons
 * @version 2025-06-19
 */
class LinkedListStackTest {

	private LinkedListStack<Integer> stack;
	
	@BeforeEach
	void SetUp() {
		stack = new LinkedListStack<>();
	}
	
	@Test
	void testIsSize() {
		assertEquals(0,stack.size());
	}
	
	@Test
	void testIsEmpty() {
		assertTrue(stack.isEmpty());
	}
	
	@Test
	void testClear() {
		stack.push(0);
		stack.clear();
		assertTrue(stack.isEmpty());
	}
	
	@Test
	void testPush() {
		stack.push(0);
		assertEquals(1,stack.size());
	}
	
	@Test
	void testPeek() {
		stack.push(0);
		assertEquals(0,stack.peek());
	}
	
	@Test
	void testPop() {
		stack.push(0);
		assertEquals(0,stack.pop());
		assertEquals(0,stack.size());
	}
	
	@Test
	void testIsStack() {
		stack.push(1);
		stack.push(2);
		stack.push(3);

		assertEquals(3,stack.pop());
		assertEquals(2,stack.pop());
		assertEquals(1,stack.pop());
	}
}

package assign06;

import java.util.NoSuchElementException;

/**
 * Creates a SinglyLinked stack based on the SinglyLinked class.
 * 
 * @author Roanan Hammons
 * @version 2025-06-18
 */
public class LinkedListStack<T> implements Stack<T>{

	
	private SinglyLinkedList<T> backingArray;
	
	
	public LinkedListStack() {
		backingArray = new SinglyLinkedList<T>();
	}
	
	/**
	 * Removes all of the elements from the stack.
	 */
	@Override
	public void clear() {
		backingArray.clear();
	}

	/**
	 * @return true if the stack contains no elements; false, otherwise.
	 */
	@Override
	public boolean isEmpty() {
		return backingArray.isEmpty();
	}

	/**
	 * Returns, but does not remove, the element at the top of the stack.
	 * 
	 * @return the element at the top of the stack
	 * @throws NoSuchElementException if the stack is empty
	 */
	@Override
	public T peek() throws NoSuchElementException {
		return backingArray.getFirst();
	}

	/**
	 * Returns and removes the item at the top of the stack.
	 * 
	 * @return the element at the top of the stack
	 * @throws NoSuchElementException if the stack is empty
	 */
	@Override
	public T pop() throws NoSuchElementException {
		return backingArray.deleteFirst();
	}

	/**
	 * Adds a given element to the stack, putting it at the top of the stack.
	 * 
	 * @param element - the element to be added
	 */
	@Override
	public void push(T element) {
		backingArray.insertFirst(element);
	}

	/**
	 * @return the number of elements in the stack
	 */
	@Override
	public int size() {
		return backingArray.size();
	}


}



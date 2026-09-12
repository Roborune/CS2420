package assign06;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Class for creating and managing a SinglyLinkedList.
 * 
 * @author Roanan Hammons
 * @version 2025-06-17
 */
public class SinglyLinkedList<T> implements List<T> {

	private Node<T> start;
	private int length;
	
	public SinglyLinkedList() {
		this.start = null;
		this.length = 0;
	}
	
	@SuppressWarnings("hiding")
	private class Node<T> {
		private Node<T> next;
		private T data;
		
		private Node(T data, Node<T> next){
			this.data = data;
			this.next = next;
		}
	}
	
	
	/**
	 * Inserts an element at the beginning of the list.
	 *
	 * @param element - the element to add
	 */
	@Override
	public void insertFirst(T element) {
		start = new Node<T>(element, start);
		length++;
	}

	/**
	 * Inserts an element at a specific position in the list.
	 * 
	 * @param index - the specified position
	 * @param element - the element to add
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index > size())
	 */
	@Override
	public void insert(int index, T element) throws IndexOutOfBoundsException {
		if (index < 0 || index > length) {
			throw new IndexOutOfBoundsException();
		} else if (index == 0) {
			insertFirst(element);
			return;
		} 
		
		Node<T> position = start;
		// loops to the node before the index.
		for (int i = 1; i < index; i++) {
			position = position.next;
		}
		position.next = new Node<T>(element, position.next);
		length++;
		
	}

	/**
	 * Gets the first element in the list.
	 * 
	 * @return the first element in the list
	 * @throws NoSuchElementException if the list is empty
	 */
	@Override
	public T getFirst() throws NoSuchElementException {
		if(length == 0) {
			throw new NoSuchElementException();
		}	
		return start.data;
	}

	/**
	 * Gets the element at a specific position in the list.
	 * 
	 * @param index - the specified position
	 * @return the element at the position
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index >= size())
	 */
	@Override
	public T get(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index > length) {
			throw new IndexOutOfBoundsException();
		}
		
		Node<T> position = start;
		// loops through the list until it arrives at the index.
		for (int i = 0; i < index; i++) {
			position = position.next;
		}

		return position.data;
	}

	/**
	 * Deletes and returns the first element from the list.
	 * 
	 * @return the first element
	 * @throws NoSuchElementException if the list is empty
	 */
	@Override
	public T deleteFirst() throws NoSuchElementException {
		if (length == 0) {
			throw new NoSuchElementException();
		}
		
		T data = start.data;
		start = start.next;
		length--;
		return data;
	}

	/**
	 * Deletes and returns the element at a specific position in the list.
	 * 
	 * @param index - the specified position
	 * @return the element at the position
	 * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index >= size())
	 */
	@Override
	public T delete(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index > length) {
			throw new IndexOutOfBoundsException();
		}else if (index == 0) { // if index is 0 replace the start.
			return deleteFirst();
		} 
		
		T data = null;
		Node<T> position = start;
		// loops to the node before the index.
		for (int i = 1; i < index; i++) {
			position = position.next;
		}
		
		// makes list skip over index.
		data = position.next.data;
		position.next = position.next.next;
		length--;

		return data;
	}

	/**
	 * Determines the index of the first occurrence of the specified element in the list, 
	 * or -1 if this list does not contain the element.
	 * 
	 * @param element - the element to search for
	 * @return the index of the first occurrence; -1 if the element is not found
	 */
	@Override
	public int indexOf(T element) {
		Node<T> position = start;
		
		// loops through list to find element in node.
		for (int i = 0; i < length; i++) {
			if(element.equals(position.data)) {
				return i;
			}
			position = position.next;
		}		
		return -1;
	}

	/**
	 * Returns the length or "size" of the list.
	 * 
	 * @return the number of elements in this list
	 */
	@Override
	public int size() {
		return length;
	}

	/**
	 * Returns a boolean if the list is empty or not.
	 * 
	 * @return true if this collection contains no elements; false, otherwise
	 */
	@Override
	public boolean isEmpty() {
		return length == 0;
	}

	/**
	 * Removes all of the elements from this list.
	 */
	@Override
	public void clear() {
		start = null;
		length = 0;
	}

	/**
	 * Generates an array containing all of the elements in this list in proper sequence 
	 * (from first element to last element).
	 * 
	 * @return an array containing all of the elements in this list, in order
	 */
	@Override
	public Object[] toArray() {
		Object[] array = new Object[length];
		
		// loops through the list adding nodes data to array.
		Node<T> position = start;
		for (int i = 0; i < length; i++) {
			array[i] = position.data;
			position = position.next;
		}
		return array;
	}

	/**
	 * @return an iterator over the elements in this list in proper sequence (from first 
	 * element to last element)
	 */
	@Override
	public Iterator<T> iterator() {
		return new SetIterator();
	}
	
	/**
	 * class for creating and managing an iterator.
	 */
	public class SetIterator implements Iterator<T>{
		private Node<T> current;
		private Node<T> previous;
		private boolean removeable;
		private int position;
		
		/**
		 * Iterator constructor.
		 */
		public SetIterator() {
			this.current = new Node<T>(null, start);
			this.previous = null;
			this.position = -1;
			this.removeable = false;
		}
		
		/**
		 * @return if the list has another node in it
		 */
		@Override
		public boolean hasNext() {
			if (length == 0) {
				return false;
			}
			return current.next != null;
		}

		/**
		 * steps the iterator down one node and returns the value inside it.
		 * 
		 * @return the next nodes data value
		 * @throws NoSuchElementException if the list does not have another value
		 */
		@Override
		public T next() {
			if(!hasNext()) {
				throw new NoSuchElementException();
			} 
			previous = current;
			current = current.next;	
			removeable = true;
			position++;
			return current.data;
		}
		
		/**
		 * removes a node from the list by linking the previous node to the next.
		 * if iterators position is at 0 removes the node by changing the starting node.
		 * 
		 * @throws NoSuchElementException if there are no values in the list.
		 */
		@Override
		public void remove() {
			if (!removeable) {
				throw new IllegalStateException();
			} else if (position <= 0) {
				start = current.next;
			} else { 
				previous.next = current.next;
				position--;
			}
			removeable = false;
			length--;
		}
		
//		@Override
//		public void remove() {
//		if (length < 1) {
//			throw new NoSuchElementException();
//		}
//		if (position > 0) {
//			SetIterator before = new SetIterator();
//			for (int i = 1; i < position; i++) {
//				before.next();
//			}
//			before.current.next = current.next;
//			
//		} else {
//			start = current.next;
//		}
//		
//		position--;
//		length--;
//		}
//	}

	}

}

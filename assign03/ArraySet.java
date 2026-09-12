package assign03;

import java.util.Collection;
import java.util.Comparator;

/**
 * A set backed by an array with no duplicate elements. Can be sorted either by
 * an Object's Comparable interface, or a Comparator.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-05-28
 */
public class ArraySet<E> implements Set<E>{
	
	private Comparator<? super E> comparator;
	private E[] array;
	private int length;
	
	/**
	 * Creates empty ArraySet of type E assuming E implements Comparable.
	 * 
	 * @throws IllegalArgumentException if type E does not implement Comparable
	 */
	@SuppressWarnings("unchecked")
	public ArraySet() {
		try {
			comparator = (o1, o2) -> ((Comparable<? super E>)o1).compareTo(o2);
		} catch (Exception e) {
			throw new IllegalArgumentException("E must implement Comparable to use empty constructor!");
		}
		array = createBackingArray(16);
	}
	
	/**
	 * Creates empty ArraySet of type E with a Comparator to sort by.
	 * 
	 * @param cmp - Comparator to sort elements with
	 */
	public ArraySet(Comparator<? super E> cmp) {
		comparator = cmp;
		array = createBackingArray(16);
	}

    /**
     * Checks if the set is empty.
     * 
     * @return true if this set is empty; otherwise false
     */
	@Override
	public boolean isEmpty() {
		return length == 0;
	}

    /**
     * Removes all the elements from this set, resulting in an empty set.
     */
	@Override
	public void clear() {
		length = 0;
	}

    /**
     * Adds an element to the set.
     *
     * @param item - the element to add
     */
	@Override
	public void add(E item) {
		int index = binarySearch(item);
		
		// If item not at index, add it
		if(index == length || comparator.compare(item, array[index]) != 0) {
			insert(item, index);
		}
	}

    /**
     * Removes and returns an element equal to the given item if
     * such an element is present.
     *
     * @param item - the element to be removed
     * @return the element that was removed if present; otherwise null
     */
	@Override
	public E remove(E item) {
		int index = binarySearch(item);
		
		// Remove item and move down elements if contained
		if (index < length && comparator.compare(item, array[index]) == 0) {
			E removedItem = array[index];
			for(int i = index; i < length; i++) {
				array[i] = array[i+1];
			}
			length--;
			return removedItem;
		}
		
		// Item not contained
		return null;
	}

    /**
     * Indicates whether this set contains all the elements in
     * the collection. If the collection is empty, this returns true.
     *
     * @param items - a collection of objects to be checked for containment in this set
     * @return true if all items are contained in this set; otherwise false
     */
	@Override
	public boolean contains(E item) {
		int index = binarySearch(item);
		return index < length && comparator.compare(item, array[index]) == 0;
	}

	@Override
	public boolean containsAll(Collection<? extends E> items) {
		for(E item : items) {
			if(!contains(item)) {
				return false;
			}
		}
		return true;
	}

    /**
     * Returns all the elements of the set in an array.
     *
     * @return array containing all elements of the set
     */
	@Override
	public Object[] toArray() {
		Object[] copy = new Object[length];
		for(int i = 0; i < length; i++) {
			copy[i] = array[i];
		}
		return copy;
	}

    /**
     * Gets the number of elements in the set.
     * 
     * @return the number of elements in the set
     */
	@Override
	public int size() {
		return length;
	}
	
	/**
	 * Creates an empty array of type E of a given length.
	 * 
	 * @param length - length of the array
	 * @return empty E[] of length
	 */
	@SuppressWarnings("unchecked")
	private E[] createBackingArray(int length) {
		return (E[]) new Object[length];
	}
	
	/**
	 * Inserts an item at the given index in the backing array, increases size,
	 * and nudges elements at and above index up one.
	 * 
	 * @param item - item to add
	 * @param index - index to insert item at
	 */
	private void insert(E item, int index) {
		// Store pointer to array, if a new backing array is created, this will allow
		// us to access the old elements
		E[] oldArray = array;
		
		// Create a double-sized backing array if length is exceeded, and add old values up to index
		if (length >= array.length) {
			array = createBackingArray(array.length*2);
			for (int i = 0; i < index; i++) {
				array[i] = oldArray[i];
			}
		}
		
		// Nudge values from index to length up
		for(int i = length; i > index; i--) {
			array[i] = oldArray[i-1];
		}
		
		// Insert item
		array[index] = item;
		length++;
	}

	/**
	 * Finds the index where item should be within array.
	 * 
	 * @param item - item to search for
	 * @return index where item should be located
	 */
	private int binarySearch(E item) {
		int min = 0;
		int max = length;
		int middle = 0;
		
		while(max > min) {
			middle = (max - min) / 2 + min;

			int comparison = comparator.compare(item, array[middle]);
			
			if(comparison == 0) { // Item found!
				return middle;
			} else if(comparison < 0) { // Item is below middle
				max = middle;
			} else { // Item is above middle
				min = middle + 1;
			}
		}
		
		// If item not found, but should be at min
		return min;
	}
}

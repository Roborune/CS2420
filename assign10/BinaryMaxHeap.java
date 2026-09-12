package assign10;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Represents a binary heap where the greatest item is the first out and the least item the last out.
 *
 * @param <T> - the type of data held in the heap
 *
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-07-16
 */
public class BinaryMaxHeap<T> implements PriorityQueue<T> {

	private Comparator<? super T> comparator;
	private Object[] backingArray;
	private int size;
	
	/**
	 * Creates an empty BinaryMaxHeap of type T assuming T implements Comparable.
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap() {
		this((o1, o2) -> ((Comparable<? super T>)o1).compareTo(o2));
	}
	
	/**
	 * Creates an empty BinaryMaxHeap of type T ordered by a comparator.
	 * 
	 * @param cmp - comparator to compare items by
	 */
	public BinaryMaxHeap(Comparator<? super T> cmp) {
		comparator = cmp;
		backingArray = new Object[2];
	}
	
	/**
	 * Creates a BinaryMaxHeap of a list of items of type T assuming T implements Comparable.
	 * 
	 * @param list - list to make into a binary heap
	 */
	@SuppressWarnings("unchecked")
	public BinaryMaxHeap(List<? extends T> list) {
		this(list, (o1, o2) -> ((Comparable<? super T>)o1).compareTo(o2));
	}
	
	/**
	 * Creates a BinaryMaxHeap of a list of items of type T ordered by a comparator.
	 * 
	 * @param cmp - comparator to compare items by
	 */
	public BinaryMaxHeap(List<? extends T> list, Comparator<? super T> cmp) {
		comparator = cmp;
		buildHeap(list);
	}
	
	/**
	 * Adds the given item to this binary heap.
	 * 
	 * @param item - to be added to this binary heap
	 */
	@Override
	public void add(T item) {
		if (size + 1 >= backingArray.length) {
			doubleBackingArray();
		}
		backingArray[size+1] = item;
		bubbleUp(size+1);
		size++;
	}

	/**
	 * Returns, but does not remove, the highest priority item this binary heap.
	 * 
	 * @return the highest priority item
	 * @throws NoSuchElementException if this binary heap is empty
	 */
	@SuppressWarnings("unchecked")
	@Override
	public T peek() throws NoSuchElementException {
		if(size <= 0) {
			throw new NoSuchElementException();
		}
		return (T)backingArray[1];
	}

	/**
	 * Extracts (removes) the highest priority item this binary heap.
	 * 
	 * @return the highest priority item
	 * @throws NoSuchElementException if this binary heap is empty
	 */
	@SuppressWarnings("unchecked")
	@Override
	public T extract() throws NoSuchElementException {
		if(size <= 0) {
			throw new NoSuchElementException();
		}
		swap(size, 1);
		size--;
		bubbleDown(1);
		return (T)backingArray[size + 1];
	}

	/**
	 * Determines the number of items in this binary heap.
	 * 
	 * @return the number of items in this binary heap
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Determines if this binary heap is empty.
	 * 
	 * @return true if this binary heap is empty, false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Empties this binary heap of items.
	 */
	@Override
	public void clear() {
		size = 0;	
	}

	/** 
	 * Generates an array of the items in this binary heap,
	 * in the same order they appear in the backing array.
	 * 
	 * @return array of items in this binary heap
	 */
	@Override
	public Object[] toArray() {
		Object[] array = new Object[size];
		for(int i = 0; i < size; i++) {
			array[i] = backingArray[i + 1];
		}
		return array; 
	}
	
	/**
	 * Recursively moves node at index up heap if item at index is greater than its parent node.
	 *
	 * @param index - index of node to bubble up from

	 */
	private void bubbleUp(int index) {
		int parent = getParent(index);
		if(parent > 0 && greaterThan(index, parent)) {
			swap(index, parent);
			bubbleUp(parent);
		}
	}
	
	/**
	 * Recursively moves node at index down heap if item at index is lesser than any child node.
	 *
	 * @param index - index of node to bubble down from
	 */
    private void bubbleDown(int index) {
		if(!isLeaf(index)){
			int greaterChild = getGreaterChild(index);
			if(greaterThan(greaterChild, index)) {
				swap(greaterChild, index);
				bubbleDown(greaterChild);
			}
		}
	}
	
    /**
     * Returns a whether the index is a leaf node.
     *
     * @param index - index of node
     * @return whether the node has a child node
     */
	private boolean isLeaf(int index) {
		return getLeftChild(index) > size;
	}
	
	/**
	 * Swaps two items at the given indices.
	 *
	 * @param indexA - index of item A
	 * @param indexB - index of item B
	 */
	private void swap(int indexA, int indexB) {
		Object temp = backingArray[indexA];
		backingArray[indexA] = backingArray[indexB];
		backingArray[indexB] = temp;
	}
	
	/**
	 * Returns the index of the greater child.
	 *
	 * @param index - index of the parent node
	 * @return index of the greater child
	 */
	private int getGreaterChild(int index) {
		int greater = getLeftChild(index);
		int rightChildIndex = getRightChild(index);
		if (rightChildIndex <= size && greaterThan(rightChildIndex, greater)){
			greater = rightChildIndex;
		}
		return greater;
	}
	
	/**
	 * Returns the index of the items parent
	 *
	 * @param index
	 * @return
	 */
	private int getParent(int index) {
		return index / 2;
	}
	
	/**
	 * Returns the index of the items left child
	 *
	 * @param index - index of item
	 * @return Index of left child
	 */
	private int getLeftChild(int index) {
		return index * 2;
	}
	
	/**
	 * Returns the index of the items right child
	 *
	 * @param index - index of item
	 * @return Index of right child
	 */
	private int getRightChild(int index) {
		return index * 2 + 1;
	}
	
	/**
	 * Returns a boolean if item at IndexA is greater than the item at IndexB
	 *
	 * @param indexA - the index of item A to compare
	 * @param indexB - the index of item B to compare
	 * @return whether item A is greater than item B
	 */
	@SuppressWarnings("unchecked")
	private boolean greaterThan(int indexA, int indexB) {
		return comparator.compare((T)backingArray[indexA], (T)backingArray[indexB]) > 0;
	}
	
	/**
	 * Builds the BinaryMaxHeap based from a list
	 *
	 * @param list - list of items
	 */
	private void buildHeap(List<? extends T> list) {
		// Fill empty heap with correct capacity with items of list
		backingArray = new Object[(int)Math.pow(2, log2(list.size()) + 1)];
		for (int i = 0; i < list.size(); i++){
			backingArray[i + 1] = list.get(i);
		}
		size = list.size();
		
		// Sort unsorted heap items
		for(int i = size / 2 + 1; i > 0; i--) {
			bubbleDown(i);
		}
	}
	
	/**
	 * Returns log2 of the integer given rounded down.
	 *
	 * @param x - value
	 * @return log2 of x
	 */
	private int log2(int x) {
		return (int)(Math.log10(x) / Math.log10(2));
	}
	
	/**
	 * Doubles the size of the backing array
	 */
	private void doubleBackingArray(){
		Object[] newBackingArray = new Object[backingArray.length*2];
		for (int i = 1; i <= size; i++){
			newBackingArray[i] = backingArray[i];
		}
		backingArray = newBackingArray;
	}
	
}

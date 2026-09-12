package assign10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * This class contains generic static methods for finding the k largest items in a list.
 * 
 * @author Prof. Parker and Josh Verhaaren and Roanan Hammons
 * @version 2025-07-16
 */
public class FindKLargest {
	
	/**
	 * Determines the k largest items in the given list, using a binary max heap and the 
	 * natural ordering of the items.
	 * 
	 * @param <E> - type of items in the list
	 * @param items - the given list
	 * @param k - the number of largest items
	 * @return a list of the k largest items, in descending order
	 * @throws IllegalArgumentException if k is negative or larger than the size of the given list
	 */
	public static <E extends Comparable<? super E>> List<E> findKLargestHeap(List<E> items, int k) throws IllegalArgumentException {
		checkKValidity(items, k);
		BinaryMaxHeap<E> maxHeap = new BinaryMaxHeap<>(items);
		ArrayList<E> list = new ArrayList<>();
		for (int i = 0; i < k; i++) {
			list.add(maxHeap.extract());
		}
	    return list;
	}

	/**
	 * Determines the k largest items in the given list, using a binary max heap.
	 * 
	 * @param <E> - type of items in the list
	 * @param items - the given list
	 * @param k - the number of largest items
	 * @param cmp - the comparator defining how to compare items
	 * @return a list of the k largest items, in descending order
	 * @throws IllegalArgumentException if k is negative or larger than the size of the given list
	 */
	public static <E> List<E> findKLargestHeap(List<E> items, int k, Comparator<? super E> cmp) throws IllegalArgumentException {
		checkKValidity(items, k);
		BinaryMaxHeap<E> maxHeap = new BinaryMaxHeap<>(items, cmp);
		ArrayList<E> list = new ArrayList<>();
		for (int i = 0; i < k; i++) {
			list.add(maxHeap.extract());
		}
	    return list;
	}

	/**
	 * Determines the k largest items in the given list, using Java's sort routine and the 
	 * natural ordering of the items.
	 * 
	 * @param <E> - type of items in the list
	 * @param items - the given list
	 * @param k - the number of largest items
	 * @return a list of the k largest items, in descending order
	 * @throws IllegalArgumentException if k is negative or larger than the size of the given list
	 */
	public static <E extends Comparable<? super E>> List<E> findKLargestSort(List<E> items, int k) throws IllegalArgumentException {
		return findKLargestSort(items, k, (o1, o2) -> ((Comparable<? super E>)o1).compareTo(o2));
	}

	/**
	 * Determines the k largest items in the given list, using Java's sort routine.
	 * 
	 * @param <E> - type of items in the list
	 * @param items - the given list
	 * @param k - the number of largest items
	 * @param cmp - the comparator defining how to compare items
	 * @return a list of the k largest items, in descending order
	 * @throws IllegalArgumentException if k is negative or larger than the size of the given list
	 */
	public static <E> List<E> findKLargestSort(List<E> items, int k, Comparator<? super E> cmp) throws IllegalArgumentException {
		checkKValidity(items, k);
		ArrayList<E> sorted = new ArrayList<>();
		for(int i = 0; i < items.size(); i++) {
			sorted.add(items.get(i));
		}
		sorted.sort(cmp);
		
		// Get K largest out of sorted array
		ArrayList<E> get = new ArrayList<E>();
		for(int i = 0; i < k; i++) {
			get.add(sorted.get(items.size() - i - 1));
		}
		return get;
	}
	
	/**
	 * Checks whether K elements can be pulled from the given list.
	 * 
	 * @param <E> - type of items in the list
	 * @param items - the given list
	 * @param k - the number of largest items
	 * @throws IllegalArgumentException if k is negative or larger than the size of the given list
	 */
	private static <E> void checkKValidity(List<E> items, int k) throws IllegalArgumentException {
		if(k < 0 || k > items.size()) {
			throw new IllegalArgumentException("K must not be negative or greater than the length of the list!");
		}
	}
}
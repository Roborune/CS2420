package assign05;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Utility class for mergesort and quicksort testing.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-06-11
 */
public class ListSorter {
	
	// Quick sort --------------------------------------------------------------------
	
	/**
	 * Sorts the given list using the quicksort algorithm.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to sort
	 * @param pivotChooser - chooser of the pivot point of each quicksort operation
	 */
	public static <T extends Comparable<? super T>> void quicksort(List<T> list, 
			PivotChooser<T> pivotChooser) {
		quicksort(list, pivotChooser, 0, list.size() - 1);
	}
	
	/**
	 * Sorts a portion of the given list recursively using the quicksort algorithm.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to sort
	 * @param pivotChooser - chooser of the pivot point of each quicksort operation
	 * @param startIndex - index to start sort at (inclusive)
	 * @param endIndex - index to end sort at (inclusive)
	 */
	private static <T extends Comparable<? super T>> void quicksort(List<T> list, PivotChooser<T> pivotChooser, int startIndex, int endIndex) {
		if(endIndex - startIndex <= 0) {
			return;
		}
		
		// Move pivot to end
		int pivotIndex = pivotChooser.getPivotIndex(list, startIndex, endIndex);
		T pivot = list.get(pivotIndex);
		swap(list, pivotIndex, endIndex);
		
		// Do swaps
		int lower = startIndex;
		int upper = endIndex - 1;
		while(true) {
			// Find larger elements on left
			while(lower < endIndex && list.get(lower).compareTo(pivot) <= 0) {
				lower++;
			}
			
			// Find smaller elements on right
			while(upper >= 0 && list.get(upper).compareTo(pivot) > 0) {
				upper--;
			}
			
			// When sorted, reinsert pivot and exit loop
			if(lower > upper) {
				swap(list, lower, endIndex);
				break;
			}
			
			// Swap smaller and larger elements
			swap(list, lower, upper);
			lower++;
			upper--;
		}
		
		// Sort halves
		quicksort(list, pivotChooser, startIndex, lower - 1);
		quicksort(list, pivotChooser, lower + 1, endIndex);
	}
	
	// Merge sort --------------------------------------------------------------------
	
	@SuppressWarnings("unchecked")
	/**
	 * Sorts the given list using the mergesort algorithm.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to sort
	 * @param threshold - length of split array at which insertion sort starts being used 
	 * 		instead of recursive merge sort (must be greater than 0)
	 */
	public static <T extends Comparable<? super T>> void mergesort(List<T> list, int threshold) {
		if(threshold <= 0) {
			throw new IllegalArgumentException("Threshold must be a positive number!");
		}
		mergeSort(list, (T[]) new Comparable[list.size()], threshold, 0, list.size() - 1);
	}
	
	/**
	 * Sorts a portion of a list recursively using the mergesort algorithm.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to sort
	 * @param temp - temporary storage array for merge (must be same length as list)
	 * @param threshold - length of split array at which insertion sort starts being used 
	 * 		instead of recursive merge sort
	 * @param startIndex - index to start merge at (inclusive)
	 * @param endIndex - index to end merge at (inclusive)
	 */
	private static <T extends Comparable<? super T>> void mergeSort(List<T> list, T[] temp, 
			int threshold, int startIndex, int endIndex) {
		if(endIndex - startIndex <= threshold) {
			insertionSort(list, startIndex, endIndex);
			return;
		}
		
		// split array, call merge sort on halves
		int midPoint = (startIndex + endIndex) / 2;
		mergeSort(list, temp, threshold, startIndex, midPoint);
		mergeSort(list, temp, threshold, midPoint + 1, endIndex);
		
		// merge array
		merge(list, temp, startIndex, midPoint, endIndex);
		
	}
	
	/**
	 * Merges two adjacent sorted portions of a list in sorted order.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to sort
	 * @param temp - temporary storage array for merge (must be same length as list)
	 * @param startIndex - index to start merge at (inclusive)
	 * @param midPoint - midpoint of two portions, the end index of the first half of the array
	 * @param endIndex - index to end merge at (inclusive)
	 */
	private static <T extends Comparable<? super T>> void merge(List<T> list, T[] temp, 
			int startIndex, int midPoint, int endIndex) {
		int firstHalf = startIndex;
		int secondHalf = midPoint + 1;
		
		for(int i = firstHalf; i <= endIndex; i++) {
			boolean pastMid = firstHalf > midPoint;
			boolean pastEnd = secondHalf > endIndex;
			
			if(pastMid || (!pastEnd && list.get(firstHalf).compareTo(list.get(secondHalf)) > 0)) {
				temp[i] = list.get(secondHalf);
				secondHalf++;
			} else {
				temp[i] = list.get(firstHalf);
				firstHalf++;
			}
		}
		
		for (int i = startIndex; i <= endIndex; i++) {
			list.set(i, temp[i]);
		}
	
	}
	
	/**
	 * Sorts a portion of a list using the insertion sort algorithm.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list of elements to sort
	 */
	private static <T extends Comparable<? super T>> void insertionSort(List<T> list, 
			int startIndex, int endIndex) {
		for(int i = startIndex + 1; i <= endIndex; i++) {
			for(int j = i - 1; j >= startIndex && list.get(j + 1).compareTo(list.get(j)) < 0; j--) {
				swap(list, j, j + 1);
			}
		}
	}
	
	/**
	 * Swaps two elements at given indexes in a list.
	 * 
	 * @param <T> - type of element in list (must implement Comparable)
	 * @param list - list to swap elements of
	 * @param indexA - index of first element to swap
	 * @param indexB - index of second element to swap
	 */
	private static <T extends Comparable<? super T>> void swap(List<T> list, int indexA, int indexB) {	
		T temp = list.get(indexA);
		list.set(indexA, list.get(indexB));
		list.set(indexB, temp);
	}
	
	// List Generators ------------------------------------------------------------------------
	
	/**
	 * Creates a list of randomly ordered integers from 1 to size.
	 * 
	 * @param size - size of list
	 * @return list of randomly ordered integers from 1 to size
	 */
	public static List<Integer> generatePermuted(int size){
		List<Integer> list = new ArrayList<Integer>();
		Random random = new Random(size);
		for (int i = 1; i <= size; i++) {
			list.add(random.nextInt(0,list.size()+1), i);
		}
		return list;
	}
	
	/**
	 * Creates a list of ascending integers from 1 to size.
	 * 
	 * @param size - size of list
	 * @return list of ascending integers from 1 to size
	 */
	public static List<Integer> generateAscending(int size){
		List<Integer> list = new ArrayList<Integer>();
		for (int i = 1; i <= size; i++) {
			list.add(i);
		}
		return list;
	}
	
	/**
	 * Creates a list of descending integers from 1 to size.
	 * 
	 * @param size - size of list
	 * @return list of descending integers from 1 to size
	 */
	public static List<Integer> generateDescending(int size){
		List<Integer> list = new ArrayList<Integer>();
		for (int i = size; i >= 1; i--) {
			list.add(i);
		}
		return list;
	}
}

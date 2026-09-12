package assign05;

import java.util.List;

/**
 * A selector for pivots using the quicksort algorithm. Selects the median value
 * of the first, middle, and last values in the list.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-06-11
 */
public class MedianOfThreePivotChooser<T extends Comparable<? super T>> implements PivotChooser<T> {

	/**
	 * Selects an element in the given List to serve as the quicksort pivot.
	 * 
	 * @param list - list containing a portion to be sorted
	 * @param leftIndex - position of first item in the sublist to be sorted
	 * @param rightIndex - position of the last item in the sublist to be sorted
	 * @return index of the list element selected to serve as the pivot
	 */
	@Override
	public int getPivotIndex(List<T> list, int leftIndex, int rightIndex) {
		int middleIndex = (leftIndex + rightIndex) / 2;
		
		// Compare each item to each other item
		int lrCompare = list.get(leftIndex).compareTo(list.get(rightIndex));
		int lmCompare = list.get(leftIndex).compareTo(list.get(middleIndex));
		int mrCompare = list.get(middleIndex).compareTo(list.get(rightIndex));
		
		/*
		 * Whichever item is the median will have one comparison to it greater than 0 and
		 * one comparison less than 0. If those two numbers are multiplied, they must be less
		 * than 0.
		 * 
		 * So, any multiplication of an items comparisons that is less than zero means that
		 * that item is the median.
		 * 
		 * If two numbers are the same (comparison = 0), one of them is the median, so also return
		 * that index in that case.
		 */
		if (lrCompare * lmCompare <= 0) { // Left is median
			return leftIndex;
		}
		if (lrCompare * mrCompare <= 0) { // Right is median
			return rightIndex;
		}
		return middleIndex;
	}

}

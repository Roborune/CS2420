package assign05;

import java.util.List;
import java.util.Random;

/**
 * A selector for pivots using the quicksort algorithm. Selects a random index
 * between the beginning and end of the list.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-06-11
 */
public class RandomPivotChooser<T extends Comparable<? super T>> implements PivotChooser<T> {

	private Random randomGenerator;
	
	/**
	 * Creates a new random pivot chooser with a random number generator.
	 */
	public RandomPivotChooser() {
		randomGenerator = new Random();
	}
	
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
		return randomGenerator.nextInt(leftIndex, rightIndex + 1);
	}

}

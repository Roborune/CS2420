package assign10;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

/**
 * Test cases for FindKLargest class.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-07-16
 */
public class FindKLargestTests {
	
	private List<String> stringsScrambled;
	private List<String> stringsAscending;
	private List<String> stringsDescending;
	
	private List<Integer> integersScrambled;
	private List<Integer> integersPortionAscending;
	private List<Integer> integersPortionDescending;
	
	private Comparator<String> stringReverseComparator;
	private Comparator<Integer> integerReverseComparator;

	
	@BeforeEach
	void setup() {
		stringReverseComparator = ((o1, o2) -> (o2).compareTo(o1));
		integerReverseComparator = ((o1, o2) -> (o2).compareTo(o1));

		
		stringsScrambled = Arrays.asList(new String[] { "y", "z", "l", "x", "u", "v", "s", "t", "q", "r", "o", "p", "n", "m",
				"w", "k", "j", "i", "h", "a", "f", "e", "d", "c", "b", "g" }); // 26 size
				
		stringsAscending = Arrays.asList(new String[] { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m",
				"n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z" });
		
		stringsDescending = Arrays.asList(new String[] { "z", "y", "x", "w", "v", "u", "t", "s", "r", "q", "p", "o",
				"n", "m", "l", "k", "j", "i", "h", "g", "f", "e", "d", "c", "b", "a" });
		
		integersScrambled = Arrays.asList(new Integer[] { 10, 3, 4, 1, 7, 2, 5, 9, 8, 100, 99, 50, 6});
		integersPortionDescending = Arrays.asList(new Integer[] { 100, 99, 50, 10, 9});
		integersPortionAscending = Arrays.asList(new Integer[] { 1, 2, 3, 4, 5});

	}
	
	
	// Small K tests -----------------------------------------------------------------
	
	@Test
	void testFindKLargestHeapSmallK() {
		List<Integer> test = FindKLargest.findKLargestHeap(integersScrambled, 5);
		assertEquals(integersPortionDescending, test);
	}
	
	@Test
	void testFindKLargestHeapCmpSmallK() {
		List<Integer> test = FindKLargest.findKLargestHeap(integersScrambled, 5, integerReverseComparator);
		assertEquals(integersPortionAscending, test);
		
	}
	
	@Test
	void testFindKLargestSortMaxSmallK() {
		List<Integer> test = FindKLargest.findKLargestSort(integersScrambled, 5);
		assertEquals(integersPortionDescending, test);
		
	}
	
	@Test
	void testFindKLargestSortCmpSmallK() {
		List<Integer> test = FindKLargest.findKLargestSort(integersScrambled, 5, integerReverseComparator);
		assertEquals(integersPortionAscending, test);
	}
	
	// K = 0 tests ---------------------------------------------------------------
	
	@Test
	void testFindKLargestHeapKZero() {
		List<String> test = FindKLargest.findKLargestHeap(stringsScrambled, 0);
		assertEquals(0, test.size());
	}
	
	@Test
	void testFindKLargestHeapKCmpZero() {
		List<String> test = FindKLargest.findKLargestHeap(stringsScrambled, 0, stringReverseComparator);
		assertEquals(0, test.size());
		
	}
	
	@Test
	void testFindKLargestSortKZero() {
		List<String> test = FindKLargest.findKLargestSort(stringsScrambled, 0);
		assertEquals(0, test.size());
		
	}
	
	@Test
	void testFindKLargestSortCmpKZero() {
		List<String> test = FindKLargest.findKLargestSort(stringsScrambled, 0, stringReverseComparator);
		assertEquals(0, test.size());
	}
	
	// K = N tests --------------------------------------------------------------
	
	@Test
	void testFindKLargestHeapMaxK() {
		List<String> test = FindKLargest.findKLargestHeap(stringsScrambled, 26);
		assertEquals(stringsDescending, test);
	}
	
	@Test
	void testFindKLargestHeapCmpMaxK() {
		List<String> test = FindKLargest.findKLargestHeap(stringsScrambled, 26, stringReverseComparator);
		assertEquals(stringsAscending, test);
		
	}
	
	@Test
	void testFindKLargestSortMaxK() {
		List<String> test = FindKLargest.findKLargestSort(stringsScrambled, 26);
		assertEquals(stringsDescending, test);
		
	}
	
	@Test
	void testFindKLargestSortCmpMaxK() {
		List<String> test = FindKLargest.findKLargestSort(stringsScrambled, 26, stringReverseComparator);
		assertEquals(stringsAscending, test);
	}
	
	// Invalid K value tests ------------------------------------------------------
	
	@Test
	void testFindKLargestHeapInvalid() {
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestHeap(stringsScrambled, 27));
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestHeap(stringsScrambled, -1));
	}
	
	@Test
	void testFindKLargestHeapCmpInvalid() {
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestHeap(stringsScrambled, 27, stringReverseComparator));
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestHeap(stringsScrambled, -1, stringReverseComparator));
	}
	
	@Test
	void testFindKLargestSortInvalid() {
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestSort(stringsScrambled, 27));
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestSort(stringsScrambled, -1));
	}
	
	@Test
	void testFindKLargestSortCmpInvalid() {
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestSort(stringsScrambled, 27, stringReverseComparator));
		assertThrows(IllegalArgumentException.class,  () -> FindKLargest.findKLargestSort(stringsScrambled, -1, stringReverseComparator));
	}
}

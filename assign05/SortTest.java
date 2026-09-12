package assign05;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class SortTest {
	
	// Sort test
	@Test
	void testMergeSort() {
		Integer[] t = new Integer[] { 9, 1, 8, 7, 10, 1823, 192, 452, 12, 90, 82, 180, 1098, 8192, 1643, 17238 
				, -10, -123, -90, 829, 830, 831, 832, 828, 844, 855, 866, 999, 999, 180, 1098 };
		ArrayList<Integer> test = new ArrayList<>();
		for (int i = 0; i < t.length; i++) {
			test.add(t[i]);
		}
		ListSorter.mergesort(test, 3);
		System.out.println(test);
	}
	
	@Test
	void testMergeSortT1() {
		Integer[] t = new Integer[] { 9, 1, 8, 7, 10, 1823, 192, 452, 12, 90, 82, 180, 1098, 8192, 1643, 17238 
				, -10, -123, -90, 829, 830, 831, 832, 828, 844, 855, 866, 999, 999, 180, 1098, -9, -9, -9 };
		ArrayList<Integer> test = new ArrayList<>();
		for (int i = 0; i < t.length; i++) {
			test.add(t[i]);
		}
		ListSorter.mergesort(test, 1);
		System.out.println(test);
		testSequential(test);
	}
	
	@Test
	void testQuickSortFirst() {
		List<Integer> test = ListSorter.generatePermuted(100);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		System.out.println("[FIRST]   " + test);
	}
	
	@Test
	void testQuickSortMedian() {
		List<Integer> test = ListSorter.generatePermuted(100);
		ListSorter.quicksort(test, new MedianOfThreePivotChooser<>());
		System.out.println("[MEDIAN]   " + test);
	}
	
	@Test
	void testQuickSortRandom() {
		List<Integer> test = ListSorter.generatePermuted(100);
		ListSorter.quicksort(test, new RandomPivotChooser<>());
		System.out.println("[RANDOM]   " + test);
	}
	
	@Test
	void testQuickSortLast() {
		List<Integer> test = ListSorter.generateDescending(100);
		System.out.println("[LAST BEFORE]   " + test);
		ListSorter.quicksort(test, (list, l, r) -> r);
		System.out.println("[LAST]   " + test);
		testSequential(test);
	}
	
	@Test
	void testGenerateAsc() {

		List<Integer> test = ListSorter.generateAscending(100);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		testSequential(test);
	}
	
	@Test
	void testGenerateDes() {
		System.out.println();

		List<Integer> test = ListSorter.generateDescending(100);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		testSequential(test);
	}
	
	@Test
	void testGenerateRng() {
		List<Integer> test = ListSorter.generatePermuted(100);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		testSequential(test);
	}
	
	@Test
	void testFirstPivotDuplicates() {
		List<Integer> test = ListSorter.generatePermuted(100);
		
		test.add(88);
		test.add(88);
		test.add(88);
		test.add(88);
		test.add(88);
		test.add(88);
		test.add(88);
		test.add(88);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		testSequential(test);
	}

	@Test
	void testMedianPivotAscending() {
		PivotChooser<Integer> p = new MedianOfThreePivotChooser<>();
		
		List<Integer> test = ListSorter.generateAscending(101);
		
		System.out.println(p.getPivotIndex(test, 0, 100));
	}
	
	@Test
	void testMedianPivotDescending() {
		PivotChooser<Integer> p = new MedianOfThreePivotChooser<>();
		
		List<Integer> test = ListSorter.generateDescending(100);
		ListSorter.quicksort(test, new FirstPivotChooser<>());
		testSequential(test);
	}
	
	@Test
	void testMedianPivotRandom() {
		PivotChooser<Integer> p = new MedianOfThreePivotChooser<>();
		
		List<Integer> test = ListSorter.generatePermuted(101);
		
		System.out.println();
		System.out.println(test.get(0));
		System.out.println(test.get(50));
		System.out.println(test.get(100));
		System.out.println(p.getPivotIndex(test, 0, 100));
		System.out.println();
	}
	
	@Test
	void test() {
		PivotChooser<Integer> p = new MedianOfThreePivotChooser<>();
		
		List<Integer> test = ListSorter.generatePermuted(11);
		
		System.out.println();
		System.out.println(test.get(0));
		System.out.println(test.get(5));
		System.out.println(test.get(10));
		System.out.println(p.getPivotIndex(test, 0, 10));
		System.out.println();
	}
	
	private void testSequential(List<Integer> list) {
		for(int i = 0; i < list.size() - 1; i++) {
			if(list.get(i).compareTo(list.get(i + 1)) > 0) {
				System.out.println(list.get(i) + " - " + list.get(i + 1) + "  at index " + i);
				fail();
			}
		}
	}
}

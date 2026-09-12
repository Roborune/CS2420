package assign03;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This class contains tests for ArraySet.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-05-28
 */
class ArraySetTest{

	private ArraySet<Integer> preSortedSet, randomSet;
	private ArraySet<String> stringSet;
	private ArrayList<Integer> preSortedSetValues;
	
	@BeforeEach
	void setUp() throws Exception {
		preSortedSet = new ArraySet<Integer>(); // 1-10
		preSortedSetValues = new ArrayList<Integer>();
		for (int i = 1; i <= 10; i++) {
			preSortedSet.add(i);
			preSortedSetValues.add(i);
		}
		
		stringSet = new ArraySet<String>(new StringComparator()); // strings or chars
		stringSet.add("Billy");
		stringSet.add("John");
		stringSet.add("Jacob");
		stringSet.add("Bathsheba");
		stringSet.add("Polly");
		stringSet.add("Bobby");

		randomSet = new ArraySet<Integer>();
		Random random = new Random(22);
		for (int i = 0; i < 12; i++) {
			int r = random.nextInt(0,100);
			randomSet.add(r);
		}
	}	
	
	@Test
	void testSize() {
		assertEquals(10,preSortedSet.size());
	}
	
	@Test
	void testClear() {
		preSortedSet.clear();
		assertEquals(0,preSortedSet.size());
	}
	
	@Test
	void testIsEmpty() {
		preSortedSet.clear();
		assertTrue(preSortedSet.isEmpty());
	}
	
	@Test
	void testAdd() {
		preSortedSet.add(0);
		assertEquals(11, preSortedSet.size());

		preSortedSet.add(11);
		assertEquals(12, preSortedSet.size());
	}
	
	@Test
	void testAddPastLength() {
		// Testing expanding array past 16
		for (int i = 11; i <= 20; i++) {
			preSortedSet.add(i);
			preSortedSetValues.add(i);
		}
		assertTrue(preSortedSet.containsAll(preSortedSetValues));
	}
	
	@Test
	void testAddDuplicate() {
		preSortedSet.add(5);
		assertEquals(10,preSortedSet.size());
	}
	
	@Test
	void testRemove() {
		assertEquals(1,preSortedSet.remove(1));
	}
	
	@Test
	void testRemoveNull() {
		assertEquals(null,preSortedSet.remove(99));
	}
	
	@Test
	void testContains() {
		assertTrue(preSortedSet.contains(5));
	}
	
	@Test
	void testContainsFalse() {
		assertFalse(preSortedSet.contains(99));
	}
	
	@Test
	void testContainsAll() {
		assertTrue(preSortedSet.containsAll(Arrays.asList(new Integer[] {1,2,3,4,5,6,7,8,9,10}))); 
	}
	
	@Test
	void testContainsAllFalse() {
		assertFalse(preSortedSet.containsAll(Arrays.asList(new Integer[] {1,2,3,4,5,99,7,8,9,10}))); 
	}
	
	@Test
	void testToArray() {
		Object[] testArray = new Object[] {1,2,3,4,5,6,7,8,9,10};
		Object[] toArray = preSortedSet.toArray();
		assertTrue(Arrays.equals(testArray, toArray));
	}
	
	@Test
	void testIsSorted() {
		Object[] values = (Object[])randomSet.toArray();
		for(int i = 0; i < values.length - 1; i++) {
			Integer v1 = (Integer)values[i];
			Integer v2 = (Integer)values[i + 1];
			assertTrue(v1.compareTo(v2) < 0);
		}
	}
	
	// ---------------------------------------------------------------------------------------------------
	// String Tests with comparator
	
	@Test
	void testComparatorSorted() {
		Object[] values = (Object[])stringSet.toArray();
		Comparator<String> cmp = new StringComparator();
		for(int i = 0; i < values.length - 1; i++) {
			String v1 = (String)values[i];
			String v2 = (String)values[i + 1];
			assertTrue(cmp.compare(v1, v2) < 0);
		}
	}
	
	@Test
	void testComparatorAdd() {
		stringSet.add("Tiffany");
		assertEquals(7, stringSet.size());

		stringSet.add("Tommy");
		assertEquals(8, stringSet.size());
	}
	
	@Test
	void testComparatorAddDuplicate() {
		stringSet.add("Billy");
		assertEquals(6, stringSet.size());
	}
	
	@Test
	void testComparatorRemove() {
		assertEquals("Bobby", stringSet.remove("Bobby"));
	}
	
	@Test
	void testComparatorRemoveNull() {
		assertEquals(null, stringSet.remove("Roanan"));
	}
	
	@Test
	void testComparatorContains() {
		assertTrue(stringSet.contains("Jacob"));
	}
	
	@Test
	void testComparatorContainsFalse() {
		assertFalse(stringSet.contains("Tiffany"));
	}
	
	/**
	 * Comparator for Strings first by length with ties broken with lexographical order.
	 */
	private static class StringComparator implements Comparator<String>{
		/**
		 * Compares Strings first by length with ties broken with lexographical order.
		 * 
		 * @param o1 - first String
		 * @param o2 - second String
		 */
		@Override
		public int compare(String o1, String o2) {
			if (o1.length() == o2.length()) {
				return o1.compareTo(o2);
			}
			return o1.length() - o2.length();
		}
	}
}

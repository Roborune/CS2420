package assign04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Comparator;

import org.junit.jupiter.api.Test;

class AnagramCheckerTest {
	
	// Sort test
	@Test
	void testSort() {
		assertEquals("abcdefg",AnagramChecker.sort("gfedcba"));
	}
	
	// Insertion sort test
	@Test
	void testInsertionSort() {
		Comparator<Integer> test = (o1, o2) -> o1.compareTo(o2);
		Integer[] sort = new Integer[] { 10, 7, 9, 2, 1, 3, 6, 4, 5, 8 };
		AnagramChecker.insertionSort(sort, test);
		assertTrue(Arrays.equals(sort, new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }));
	}
	
	@Test
	void testInsertionSortPreSorted() {
		Comparator<Integer> test = (o1, o2) -> o1.compareTo(o2);
		Integer[] sort = new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		AnagramChecker.insertionSort(sort, test);
		assertTrue(Arrays.equals(sort, new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }));
	}
	
	@Test
	void testInsertionSortReverse() {
		Comparator<Integer> test = (o1, o2) -> o1.compareTo(o2);
		Integer[] sort = new Integer[] { 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 };
		AnagramChecker.insertionSort(sort, test);
		assertTrue(Arrays.equals(sort, new Integer[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }));
	}
	
	// areAnagram tests
	@Test
	void testAreAnagramsShort() {
		assertTrue(AnagramChecker.areAnagrams("a","a"));
	}
	
	@Test
	void testAreAnagramsLong() {
		assertTrue(AnagramChecker.areAnagrams("undefinability","unidentifiably"));
	}
	
	@Test
	void testAreAnagramsCapital() {
		assertTrue(AnagramChecker.areAnagrams("RAT","art"));
	}
	
	@Test
	void testAreAnagramsMultipleLetters() {
		assertFalse(AnagramChecker.areAnagrams("food","fod"));
	}
	
	@Test
	void testAreAnagramFalse() {
		assertFalse(AnagramChecker.areAnagrams("Billy","Bobby"));
	}
	
	// Largest anagram group tests
	@Test
	void testLargestAnagramGroupAverage() {
		String[] input = new String[] {
				"act", "god", "cat", "dog", 
				"tac", "listen", "silent", "enlist", "tra",
				"abc", "cab", "bac", "rat", "tar", 
				"art"};
		assertTrue(Arrays.equals(AnagramChecker.getLargestAnagramGroup(input), 
				new String[] { "tra", "rat", "tar", "art" }));
	}
	
	@Test
	void testLargestAnagramGroupNoAnagram() {
		String[] input = new String[] {"a","b","c","d","e","f"};
		assertTrue(Arrays.equals(AnagramChecker.getLargestAnagramGroup(input), new String[0]));
	}
	
	@Test
	void testLargestAnagramGroupDuplicates() {
		String[] input = new String[] {"a","a","b","b","c","c"};
		assertTrue(Arrays.equals(AnagramChecker.getLargestAnagramGroup(input), new String[] {"a","a"}));
	}
	
	// Largest anagram group in file tests
	@Test 
	void testGivenAnagramFile() {
		assertTrue(Arrays.equals(AnagramChecker.getLargestAnagramGroup("src/assign04/sample_word_list.txt"),
				new String[] {"carets", "Caters", "caster", "crates", "Reacts", "recast", "traces"}));
	}
	
	@Test 
	void testLongAnagramFile() {
		// 10000 word list found at: https://www.mit.edu/~ecprice/wordlist.10000
		// Doesn't have as many anagrams, but lots of words
		assertEquals(AnagramChecker.getLargestAnagramGroup("src/assign04/entireDictionary.txt").length, 4);
	}
	
//	@Test 
//	void theTrueTest() {
//		// 178395 words, the real test
//		String[] theDictionary = AnagramChecker.getLargestAnagramGroup("src/assign04/realEntireDictionary.txt");
//		System.out.println(Arrays.toString(theDictionary));
//		assertEquals(theDictionary.length,10);
//	}
	


}

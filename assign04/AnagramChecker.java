package assign04;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class AnagramChecker {
	
	/**
	 * Returns the version of the input string in which the characters are sorted lexicographically.
	 * 
	 * @param string - string to sort
	 * @return lexicographically sorted string
	 */
	public static String sort(String string) {
		char[] characters = string.toCharArray();
		Character[] sortedCharacters = new Character[characters.length];
		for(int i = 0; i < characters.length; i++) {
			sortedCharacters[i] = characters[i];
		}
		
		insertionSort(sortedCharacters, (o1, o2) -> o1.compareTo(o2));
		
		String sortedString = "";
		for(int i = 0; i < sortedCharacters.length; i++) {
			sortedString += sortedCharacters[i];
		}
		return sortedString;
	}
	
	/**
	 * Sorts an array with the given comparator using the insertion sort algorithm.
	 * 
	 * @param <T> - type of array
	 * @param array - array of elements to sort
	 * @param cmp - Comparator to sort array by
	 */
	public static <T> void insertionSort(T[] array, Comparator<? super T> cmp) {
		Arrays.sort(array,cmp);
		
//		for(int i = 1; i < array.length; i++) { my friggin gosh
//			for(int j = i - 1; j >= 0 && cmp.compare(array[j + 1], array[j]) < 0; j--) {
//				T temp = array[j + 1];
//				array[j + 1] = array[j];
//				array[j] = temp;
//			}
//		}
	}
	
	/**
	 * Tests whether two strings are anagrams.
	 * 
	 * @param s1 - first string
	 * @param s2 - second string
	 * @return whether the two strings are anagrams
	 */
	public static boolean areAnagrams(String s1, String s2) {
		if(s1.length() == s2.length()) {
			return sort(s1.toLowerCase()).equals(sort(s2.toLowerCase()));
		}
		return false;
	}
	
	/**
	 * Returns the largest group of anagrams in the input array of words, in no particular order.  
	 * Returns an empty array if there are no anagrams in the input array.
	 * 
	 * @param strings - an array of strings
	 * @return array of the longest sequence of anagrams
	 */
	public static String[] getLargestAnagramGroup(String[] strings) {
		// Copy array
		String[] sorted = new String[strings.length];
		for(int i = 0; i < strings.length; i++) {
			sorted[i] = strings[i];
		}
				
		// Sort array so anagrams are next to each other
		insertionSort(sorted, (s1, s2) -> {
			return sort(s1.toLowerCase()).compareTo(sort(s2.toLowerCase()));
		});

		// Find largest group of anagrams in sorted array
		int mostStartIndex = 0;
		int mostEndIndex = 0;
		int currentStartIndex = 0;
		for(int i = 0; i < sorted.length - 1; i++) {
			if(!areAnagrams(sorted[i], sorted[i + 1])) {
				currentStartIndex = i + 1;
				continue;
			}
			if(i + 1 - currentStartIndex > mostEndIndex - mostStartIndex) {
				mostStartIndex = currentStartIndex;
				mostEndIndex = i + 1;
			}
			
		}
		
		// If no anagrams get empty array
		if(mostEndIndex - mostStartIndex <= 0) {
			return new String[0];
		}
		
		// Get new array of largest group of anagrams
		String[] anagrams = new String[mostEndIndex - mostStartIndex + 1];
		for(int i = 0; i < anagrams.length; i++) {
			anagrams[i] = sorted[i + mostStartIndex];
		}
		return anagrams;
	}
	
	/**
	 * Reads a file and gets the largest group of anagrams in no particular order.
	 * Assumes there are no spaces and words are separated by new lines, and will return
	 * an empty array if no anagrams are found or if reading the file failed.
	 * 
	 * @param filename - file to read from (relative location)
	 * @return array of words that make up the largest group of anagrams in the file
	 */
	public static String[] getLargestAnagramGroup(String filename) {
		try {
			File file = new File(filename);
			
			// Read lines into ArrayList (each line is a word)
			Scanner reader = new Scanner(file);
			ArrayList<String> words = new ArrayList<>();
			while(reader.hasNextLine()) {
				words.add(reader.nextLine());
			}
			reader.close();
			
			// Turn ArrayList into String[] and get anagrams
			String[] wordArray = new String[words.size()];
			wordArray = words.toArray(wordArray);
			return getLargestAnagramGroup(wordArray);
		} catch (IOException e) { // reading file failed
			return new String[0];
		}
	}
}

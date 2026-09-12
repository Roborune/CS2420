package assign09;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

/**
 * Test cases for HashTable and different student hashes.
 *
 *
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-07-09
 */
class HashTableTest {
	
	private HashTable<Integer, String> emptyIntTable;
	private HashTable<String, String> stringTable;
	private HashTable<StudentBadHash, Double> badStudentGPATable;
	private HashTable<StudentMediumHash, Integer> mediumStudentAgeTable;
	private HashTable<StudentGoodHash, String> goodStudentStringTable;
	
	@BeforeEach
	void startUp() {
		
		stringTable = new HashTable<>();
		stringTable.put("Bobby", "Bobby");
		stringTable.put("Billy", "Bobby");
		stringTable.put("Sarah", "Generic");
		stringTable.put("Josh", "V");
		stringTable.put("Roanan", "Hammons");

		emptyIntTable = new HashTable<>();

		badStudentGPATable = new HashTable<>();
		badStudentGPATable.put(new StudentBadHash(102399, "Billy", "Bobby"), 2.3);
		badStudentGPATable.put(new StudentBadHash(283751, "Bobby", "Bobby"), 3.2);
		badStudentGPATable.put(new StudentBadHash(923058, "Joey", "JoJo"), 1.3);
		
		mediumStudentAgeTable = new HashTable<>();
		mediumStudentAgeTable.put(new StudentMediumHash(102399, "Billy", "Bobby"), 19);
		mediumStudentAgeTable.put(new StudentMediumHash(283751, "Bobby", "Bobby"), 22);
		mediumStudentAgeTable.put(new StudentMediumHash(923058, "Joey", "JoJo"), 18);
		mediumStudentAgeTable.put(new StudentMediumHash(293013, "Little", "JoJo"), 4);
		mediumStudentAgeTable.put(new StudentMediumHash(888888, "Big", "Tony"), 56);
		mediumStudentAgeTable.put(new StudentMediumHash(000001, "The", "Reckoning"), 992845);
		
		goodStudentStringTable = new HashTable<>();
		goodStudentStringTable.put(new StudentGoodHash(102399, "Billy", "Bobby"),
				"Supercalifragilisticexpialidocious");
		goodStudentStringTable.put(new StudentGoodHash(283751, "Bobby", "Bobby"), "Huzzah");
		goodStudentStringTable.put(new StudentGoodHash(923058, "Joey", "JoJo"), "Yippie");
		
	}
	
	// Clear Tests
	
	@Test
	void testClearEmpty() {
		emptyIntTable.clear();
		assertEquals(0,emptyIntTable.size());
	}
	
	@Test
	void testClearSize() {
		stringTable.clear();
		assertEquals(0,stringTable.size());
	}
	
	@Test
	void testClearGet() {
		stringTable.clear();
		assertFalse(stringTable.containsKey("Roanan"));
	}
	
	// ContainsKey tests
	
	@Test
	void testContainsKey() {
		assertTrue(stringTable.containsKey("Roanan"));
	}
	
	@Test
	void testContainsKeyFalse() {
		assertFalse(stringTable.containsKey("Joe"));
	}
	
	@Test
	void testContainsKeyFalseAfterDelete() {
		stringTable.remove("Roanan");
		assertFalse(stringTable.containsKey("Roanan"));
	}
	
	@Test
	void testContainsKeyEmpty() {
		assertFalse(emptyIntTable.containsKey(0));
	}
	
	// ContainsValue tests
	
	@Test
	void testContainsValueTrue() {
		assertTrue(stringTable.containsValue("Bobby"));
	}
	
	@Test
	void testContainsValueFalse() {
		assertFalse(stringTable.containsValue("Joey"));
	}
	
	@Test
	void testContainsValueAfterDelete() {
		stringTable.remove("Sarah");
		assertFalse(stringTable.containsValue("Generic"));
	}
	
	@Test
	void testContainsValueEmpty() {
		assertFalse(emptyIntTable.containsValue("Something"));
	}
	
	// Entries test
	
	@Test
	void testEntries() {
		List<MapEntry<String, String>> testList = stringTable.entries();
		MapEntry<String, String> me = new MapEntry<>("Roanan","Hammons");
		assertTrue(testList.contains(me));
	}
	
	@Test
	void testEntriesEmpty() {
		List<MapEntry<Integer, String>> testList = emptyIntTable.entries();
		assertEquals(0, testList.size());
	}
	
	@Test
	void testEntriesAfterRemoval() {
		stringTable.remove("Roanan");
		List<MapEntry<String, String>> testList = stringTable.entries();
		MapEntry<String, String> me = new MapEntry<>("Roanan","Hammons");
		assertFalse(testList.contains(me));
	}
	
	
	// Get tests
	
	@Test
	void testGetNormal() {
		assertEquals("V", stringTable.get("Josh"));
	}
	
	@Test
	void testGetAfterDelete() {
		stringTable.remove("Bobby");
		assertNull(stringTable.get("Bobby"));
	}
	
	@Test
	void testGetNull() {
		assertThrows(NullPointerException.class, () -> stringTable.get(null));
	}
	
	@Test
	void testGetEmpty() {
		assertNull(emptyIntTable.get(10));
	}
	
	@Test
	void testGetDoesntContain() {
		assertNull(stringTable.get("Who?"));
	}
	
	// IsEmpty tests
	
	@Test
	void testIsEmptyInitial() {
		assertTrue(new HashTable<String, Integer>().isEmpty());
	}
	
	@Test
	void testIsEmptyFalse() {
		assertFalse(stringTable.isEmpty());
	}
	
	@Test
	void testIsEmptyAfterRemove() {
		stringTable.remove("Bobby");
		stringTable.remove("Billy");
		stringTable.remove("Sarah");
		stringTable.remove("Josh");
		stringTable.remove("Roanan");
		assertTrue(stringTable.isEmpty());
	}
	
	@Test
	void testIsEmptyAfterClear() {
		badStudentGPATable.clear();
		assertTrue(badStudentGPATable.isEmpty());
	}
	
	// Put tests
	
	@Test
	void testPutContains() {
		assertFalse(badStudentGPATable.containsKey(new StudentBadHash(382932, "New", "Student")));
		badStudentGPATable.put(new StudentBadHash(382932, "New", "Student"), 4.0);
		assertTrue(badStudentGPATable.containsKey(new StudentBadHash(382932, "New", "Student")));
	}
	
	@Test
	void testPutDeletedBefore() {
		badStudentGPATable.remove(new StudentBadHash(283751, "Bobby", "Bobby"));
		badStudentGPATable.put(new StudentBadHash(283751, "Bobby", "Bobby"), 3.5);
		assertTrue(badStudentGPATable.containsKey(new StudentBadHash(283751, "Bobby", "Bobby")));
		assertEquals(3, badStudentGPATable.size());
	}
	
	@Test
	void testPutSize() {
		badStudentGPATable.put(new StudentBadHash(382932, "New", "Student"), 4.0);
		assertEquals(4, badStudentGPATable.size());
	}
	
	@Test
	void testPutVeryLarge() {
		Random rng = new Random(100);
		for(int i = 0; i < 10000; i++) {
			emptyIntTable.put(rng.nextInt(), "Bobby " + i);
		}
		
		rng.setSeed(100);
		assertEquals(10000,emptyIntTable.size());
		for(int i = 0; i < 10000; i++) {
			assertTrue(emptyIntTable.containsKey(rng.nextInt()));
			assertTrue(emptyIntTable.containsValue("Bobby " + i));
		}
	}
	
	// Remove tests
	
	@Test
	void testRemove() {
		assertEquals("Hammons", stringTable.remove("Roanan"));
	}
	
	@Test
	void testRemoveSize() {
		stringTable.remove("Roanan");
		assertEquals(4, stringTable.size());
	}
	
	@Test
	void testRemoveFalse() {
		assertEquals(null, stringTable.remove("Joe"));
	}

	@Test
	void testRemoveTwice() {
		stringTable.remove("Roanan");
		assertEquals(null, stringTable.remove("Roanan"));
	}
	
	@Test
	void testRemoveEmpty() {
		assertEquals(null, emptyIntTable.remove(0));
	}
	
	@Test
	void testRemoveNull() {
		assertThrows(NullPointerException.class, () -> stringTable.remove(null));
	}
	
	// Size tests
	
	@Test
	void testSize() {
		assertEquals(5,stringTable.size());
	}
	
	@Test
	void testSizeInitial() {
		assertEquals(0,emptyIntTable.size());
	}
	
	// Tests with different student hashes
	
	@Test
	void badStudentHashTests() {
		//containsKey
		assertTrue(badStudentGPATable.containsKey(new StudentBadHash(102399, "Billy", "Bobby")));
		assertFalse(badStudentGPATable.containsKey(new StudentBadHash(12345678, "Human", "Man")));
		
		//add
		badStudentGPATable.put(new StudentBadHash(12345678, "Human", "Man"), 0.0);
		assertTrue(badStudentGPATable.containsKey(new StudentBadHash(12345678, "Human", "Man")));
		
		//remove
		badStudentGPATable.remove(new StudentBadHash(283751, "Bobby", "Bobby"));
		assertFalse(badStudentGPATable.containsKey(new StudentBadHash(283751, "Bobby", "Bobby")));
	}
	
	@Test
	void mediumStudentHashTests() {
		//containsKey
		assertTrue(mediumStudentAgeTable.containsKey(new StudentMediumHash(888888, "Big", "Tony")));
		assertFalse(mediumStudentAgeTable.containsKey(new StudentMediumHash(12345678, "Human", "Man")));
		
		//add
		mediumStudentAgeTable.put(new StudentMediumHash(12345678, "Human", "Man"), 40);
		assertTrue(mediumStudentAgeTable.containsKey(new StudentMediumHash(12345678, "Human", "Man")));
		
		//remove
		mediumStudentAgeTable.remove(new StudentMediumHash(293013, "Little", "JoJo"));
		assertFalse(mediumStudentAgeTable.containsKey(new StudentMediumHash(293013, "Little", "JoJo")));
	}
	
	@Test
	void goodStudentHashTests() {
		//containsKey
		assertTrue(goodStudentStringTable.containsKey(new StudentGoodHash(102399, "Billy", "Bobby")));
		assertFalse(goodStudentStringTable.containsKey(new StudentGoodHash(87654321, "Man", "Human")));

		//add
		goodStudentStringTable.put(new StudentGoodHash(Integer.MAX_VALUE, "Kirby", "Popstar"), "Poyo");
		assertTrue(goodStudentStringTable.containsKey(new StudentGoodHash(Integer.MAX_VALUE, "Kirby", "Popstar")));

		//remove
		assertEquals("Poyo",goodStudentStringTable.remove(new StudentGoodHash(Integer.MAX_VALUE, "Kirby", "Popstar")));

	}

}

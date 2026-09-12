package assign10;


import java.util.List;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.*;
import static org.junit.Assert.*;

public class BinaryMaxHeapTests {

	private BinaryMaxHeap<Integer> maxHeapDescending;
	private BinaryMaxHeap<Integer> maxHeapPermuted;
	private BinaryMaxHeap<String> stringHeap;
	private BinaryMaxHeap<String> stringLengthHeap;
	private BinaryMaxHeap<Double> emptyHeap;
	private Comparator<String> stringLengthComparator;
	private Random rng;

	@BeforeEach
	void setup() {
		emptyHeap = new BinaryMaxHeap<>();
		
		rng = new Random(100);
		maxHeapPermuted = new BinaryMaxHeap<>();
		for(int i = 0; i < 30; i++) {
			maxHeapPermuted.add(rng.nextInt(100));
		}

		maxHeapDescending = new BinaryMaxHeap<>();
		for (int i = 20; i > 0; i--) { 
			maxHeapDescending.add(i);
		}
		
		List<String> strings = Arrays.asList(new String[] {
			"Billy",
			"Bobby",
			"Something",
			"123456",
			"[[TEST]]",
			"Human Man",
			"Tacocat",
			"Something2",
			"\"null\"",
			"D",
			"C",
			"A",
			"B",
			"E",
			"Ωmega" 
		}); // 15 size
		stringHeap = new BinaryMaxHeap<>(strings);
		
		stringLengthComparator = (o1, o2) -> o1.length() - o2.length();
		stringLengthHeap = new BinaryMaxHeap<>(strings, stringLengthComparator);
	}

	// Constructor tests -------------------------------------------------------------------------------------
	
	@Test
	void testNormalConstructor() {
		BinaryMaxHeap<Integer> testHeap = new BinaryMaxHeap<>();
		testHeap.add(1);
		testHeap.add(2);
		testHeap.add(3);
		assertEquals((Integer)3, testHeap.peek());

	}
	
	@Test
	void testComparatorConstructor() {
		BinaryMaxHeap<Integer> testHeap = new BinaryMaxHeap<>((o1, o2) -> (o2).compareTo(o1));
		testHeap.add(1);
		testHeap.add(2);
		testHeap.add(3);
		assertEquals((Integer)1, testHeap.peek());
	}
	
	@Test
	void testListConstructor() {
		List<Integer> list = Arrays.asList(new Integer[] {
			1,
			2,
			3
		});
		BinaryMaxHeap<Integer> testHeap = new BinaryMaxHeap<>(list);
		assertEquals((Integer)3, testHeap.peek());
	}
	
	@Test
	void testComparatorListConstructor() {
		List<Integer> list = Arrays.asList(new Integer[] {
			1,
			2,
			3
		});
		BinaryMaxHeap<Integer> testHeap = new BinaryMaxHeap<>(list, (o1, o2) -> (o2).compareTo(o1));
		assertEquals((Integer)1, testHeap.peek());		
	}
	

	// Add tests ---------------------------------------------------------------------------------------

	@Test
	void testAddNormal() {
		stringHeap.add("INSERT");
		String lastItem = stringHeap.extract();
		
		boolean foundInserted = false;
		while(!stringHeap.isEmpty()) {
			if(stringHeap.peek().equals("INSERT")) {
				foundInserted = true;
			}
			assertTrue(lastItem.compareTo(stringHeap.extract()) >= 0);
		}
		assertTrue(foundInserted);
	}
	
	@Test
	void testAddComparator() {
		stringLengthHeap.add("INSERT");
		String lastItem = stringLengthHeap.extract();
		while(!stringLengthHeap.isEmpty()) {
			assertTrue(stringLengthComparator.compare(lastItem, stringLengthHeap.extract()) >= 0);
		}
	}
	
	@Test
	void testAddToEmpty() {
		emptyHeap.add(20.0123);
		assertEquals((Double)20.0123, emptyHeap.peek());
	}
	
	@Test
	void testAddSizeAfter() {
		assertEquals(15, stringHeap.size());
		stringHeap.add("New Thing");
		assertEquals(16, stringHeap.size());
	}
	
	@Test
	void testSizeAfterAdd() {
		emptyHeap.add(10.0);
		assertEquals(1, emptyHeap.size());
	}
	
	@Test
	void testAddDuplicate() {
		stringHeap.add("Something");
		String lastItem = stringHeap.extract();
		while(!stringHeap.isEmpty()) {
			assertTrue(lastItem.compareTo(stringHeap.extract()) >= 0);
		}
	}

	@Test
	void testAddMultipleDuplicates() {
		maxHeapDescending.add(20);
		maxHeapDescending.add(20);
		maxHeapDescending.add(4);
		maxHeapDescending.add(1);
		Integer lastItem = maxHeapDescending.extract();
		while(!maxHeapDescending.isEmpty()) {
			assertTrue(lastItem.compareTo(maxHeapDescending.extract()) >= 0);
		}
	}
	
	
	@Test
	void testAddAlot() {
		for (int i = 0; i < 70; i++){
			maxHeapPermuted.add(rng.nextInt(100));
		}	
		assertEquals(100, maxHeapPermuted.size());

	}
	
	// Peek tests -------------------------------------------------------------------------------
	
	@Test
	void testPeek() {
		assertEquals((Integer)20, maxHeapDescending.peek());
	}
	
	@Test
	void testPeekComparator() {
		stringLengthHeap.add("INSERT");
		String lastItem = stringLengthHeap.extract();
		assertTrue(stringLengthComparator.compare(lastItem, stringLengthHeap.peek()) >= 0);
	}
	
	@Test
	void testPeekAfterRemoval() {
		maxHeapDescending.extract();
		assertEquals((Integer)19, maxHeapDescending.peek());
	}
	
	@Test
	void testPeekEmpty() {
		assertThrows(NoSuchElementException.class, () -> { emptyHeap.peek(); });
	}

	// Extract tests ------------------------------------------------------------------------------

	@Test
	void testExtractOrder() {
		Integer lastItem = maxHeapPermuted.extract();
		while(!maxHeapPermuted.isEmpty()) {
			assertTrue(lastItem.compareTo(maxHeapPermuted.extract()) >= 0);
		}
	}
	
	@Test
	void testExtractComparator() {
		stringLengthHeap.add("INSERT");
		String lastItem = stringLengthHeap.extract();
		assertTrue(stringLengthComparator.compare(lastItem, stringLengthHeap.extract()) >= 0);
	}
	
	@Test
	void testExtractRemovesElement() {
		Integer firstItem = maxHeapPermuted.extract();
		assertNotEquals(firstItem, maxHeapPermuted.peek());
	}
	
	@Test
	void testExtractEmpty() {
		assertThrows(NoSuchElementException.class, () -> emptyHeap.extract());
	}
	
	@Test
	void testExtractAfterRemoveAll() {
		while(!maxHeapPermuted.isEmpty()) {
			maxHeapPermuted.extract();
		}
		assertThrows(NoSuchElementException.class, () -> maxHeapPermuted.extract());
	}
	
	@Test
	void testExtractSizeAfter() {
		assertEquals(30, maxHeapPermuted.size());
		maxHeapPermuted.extract();
		assertEquals(29, maxHeapPermuted.size());
	}
	
	// Size tests --------------------------------------------------------------------------------

	@Test
	void testSize() {
		assertEquals(20, maxHeapDescending.size());
	}
	
	@Test
	void testSizeEmpty() {
		assertEquals(0, emptyHeap.size());
	}
	
	@Test
	void testSizeListConstructor() {
		assertEquals(15, stringHeap.size());
	}

	// Clear tests ----------------------------------------------------------------------------------
	
	@Test
	void testClear() {
		maxHeapDescending.clear();
		assertEquals(0,maxHeapDescending.size());
	}

	@Test
	void testClearEmpty() {
		maxHeapDescending.clear();
		assertEquals(0,emptyHeap.size());
	}
	
	@Test
	void testPeekAfterClear() {
		maxHeapDescending.clear();
		assertThrows(NoSuchElementException.class, () -> { maxHeapDescending.peek(); });
	}
	
	@Test
	void testExtractAfterClear() {
		maxHeapDescending.clear();
		assertThrows(NoSuchElementException.class, () -> { maxHeapDescending.extract(); });
	}
	
	// IsEmpty tests ----------------------------------------------------------------------------------
	
	@Test
	void testIsEmpty() {
		assertTrue(emptyHeap.isEmpty());
	}
	
	@Test
	void testIsNotEmpty() {
		assertFalse(maxHeapDescending.isEmpty());
	}
	
	@Test
	void testIsEmptyAfterClear() {
		maxHeapDescending.clear();
		assertTrue(maxHeapDescending.isEmpty());
	}

	// ToArray tests -------------------------------------------------------------------------------------

	@Test
	void testToArray() {
		assertArrayEquals(new Object[] {20,19,18,17,16,15,14,13,12,11,10,9,8,7,6,5,4,3,2,1}, maxHeapDescending.toArray());
	}
	
	@Test
	void testStringToArray() {
		assertArrayEquals(new String[] {
			"Ωmega",
			"[[TEST]]",
			"Tacocat",
			"Something2",
			"D",
			"Human Man", 
			"Something",
			"123456",
			"\"null\"",
			"Bobby",
			"C",
			"A",
			"B",
			"E",
			"Billy"
		}, stringHeap.toArray());
	}

}

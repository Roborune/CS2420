package assign06;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for SinglyLinkedLists
 * 
 * @author Roanan Hammons
 * @version 2025-06-19
 */
class SinglyLinkedListTest {

	private SinglyLinkedList<Integer> list;
	private SinglyLinkedList<Integer> emptyList;
	private SinglyLinkedList<Integer> smallList;
	private SinglyLinkedList<Character> charList;
	private Iterator<Integer> ity; // a nicknake I suppose
	private boolean equals;
	


	
	
	@BeforeEach
	void SetUp() {
		
		list = new SinglyLinkedList<>();
		for (int i = 20; 0 <= i; i--) { // list of 21 length
			list.insertFirst(i);
		}
		
		emptyList = new SinglyLinkedList<>(); // list with nothing in it
		
		smallList = new SinglyLinkedList<>();
		for (int i = 2; 0 <= i; i--) { // list of 3 length
			smallList.insertFirst(i);
		}
		
		charList = new SinglyLinkedList<>();
		for (int i = 90; 65 <= i; i--) { // list of the aplhabet
			charList.insertFirst((char)i);
		}
		
		ity = list.iterator();
		equals = true;
	}

	// Refrence test
	@Test
	void refrence() {
		// keeping these for refrence, please dont dock me points.
		System.out.println("list: " + Arrays.toString(list.toArray()));
		System.out.println("smallList: " + Arrays.toString(smallList.toArray()));
		System.out.println("charList: " + Arrays.toString(charList.toArray()));
		System.out.println("emptyList: " + Arrays.toString(emptyList.toArray()));

	}
	
	// basic tests -----------------------------------------
	
	@Test
	void testSize() {
		assertEquals(21,list.size());
	}
	
	@Test
	void testClear() {
		list.clear();
		assertEquals(0,list.size());
	}
	
	@Test
	void testIsEmpty() {
		assertTrue(emptyList.isEmpty());
	}
	
	@Test
	void testToArray() {
		Object[] listArray = smallList.toArray();
		
		for (int i = 0; i < listArray.length; i++) {
			if ((int)listArray[i] != i) {
				equals = false;
				break;
			}
		}
		assertTrue(equals);
	}
	
	@Test
	void testIndexOf() {
		assertEquals(5, list.indexOf(5));
	}
	
	@Test
	void testGet() {
		assertEquals(5, (int)list.get(5));
	}
	
	@Test
	void testGetFirst() {
		assertEquals(0, (int)list.getFirst());
	}
	
	@Test
	void testInsert() {
		list.insert(10,999);
		assertEquals(999, (int)list.get(10));
	}
	
	@Test 
	void testDeleteFirst() {
		list.deleteFirst();
		assertEquals(1, (int)list.getFirst());
	}
	
	@Test
	void testDelete() {
		list.delete(10);
		assertEquals(11, (int)list.get(10));
	}
	
	// edge cases -----------------------------------------
	
	@Test
	void testInsertFirstEmpty() {
		emptyList.insertFirst(999);
		assertEquals(999, (int)emptyList.getFirst());
	}
	
	@Test 
	void testInsertEmpty() {
		emptyList.insert(0,999);
		assertEquals(999, (int)emptyList.getFirst());
	}
	
	@Test
	void testInsertFirst() {
		list.insertFirst(999);
		assertEquals(999, (int)list.getFirst());
	}
	
	@Test
	void testInsertZero() {
		list.insert(0,999);
		assertEquals(999, (int)list.getFirst());
	}
	
	@Test
	void testInsertEnd() {
		list.insert(21,999);
		assertEquals(999, (int)list.get(21));
	}
	
	@Test
	void testDeleteZero() {
		list.delete(0);
		assertEquals(1, (int)list.getFirst());
	}
	
	@Test
	void testDeleteEnd() {
		list.delete(20);
		assertEquals(20, (int)list.size());
	}
	
	@Test
	void testIndexNotFound() {
		assertEquals(-1, list.indexOf(999));
	}
	
	@Test
	void testDeleteWholeList() {
		smallList.deleteFirst();
		smallList.deleteFirst();
		smallList.deleteFirst();
		assertEquals(0,smallList.size());
	}
	
	// throw tests ---------------------------------------------------------------
	
	@Test
	void testInsertNegative() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.insert(-1,999));
	}
	
	@Test
	void testInsertOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.insert(999,999));
	}
	
	@Test
	void testGettNegative() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
	}
	
	@Test
	void testGetOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(999));
	}
	
	@Test
	void testDeleteNegative() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.delete(-1));
	}
	
	@Test
	void testDeleteOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.delete(999));
	}
	
	@Test
	void testDeleteFirstTooMuch() {
		smallList.deleteFirst();
		smallList.deleteFirst();
		smallList.deleteFirst();
		assertThrows(NoSuchElementException.class, () -> smallList.deleteFirst());
	}
	
	// Generic tests -------------------------------------------------------------
	
	@Test
	void testGenericSize() {
		assertEquals(26,charList.size());
	}
	
	@Test
	void testGenericClear() {
		charList.clear();
		assertEquals(0,charList.size());
	}
	
	@Test
	void testGenericToArray() {
		Object[] listArray = charList.toArray();
		boolean equals = true;
		
		for (int i = 0; i < listArray.length; i++) {
			if ((char)listArray[i] != 'A'+i) {
				equals = false;
				break;
			}
		}
		assertTrue(equals);
	}
	
	@Test
	void testGenericIndexOf() {
		assertEquals(17, charList.indexOf('R'));
	}
	
	@Test
	void testGenericGet() {
		assertEquals('R', (char)charList.get(17));
	}
	
	@Test
	void testGenericGetFirst() {
		assertEquals('A', (char)charList.getFirst());
	}
	
	@Test
	void testGenericInsert() {
		charList.insert(10,'Ω');
		assertEquals('Ω', (char)charList.get(10));
	}
	
	@Test 
	void testGenericDeleteFirst() {
		charList.deleteFirst();
		assertEquals('B', (char)charList.getFirst());
	}
	
	@Test
	void testGenericDelete() {
		charList.delete(17);
		assertEquals('S', (char)charList.get(17));
	}
	
	// Iterator tests ----------------------------------------------------------
	
	@Test
	void testIteratorHasNext() {		
		for (int i = 0; i < list.size(); i++) {
			if(!ity.hasNext()) {
				equals = false;
				break;
			}
			ity.next();
		}
		assertTrue(equals);
	}
	
	@Test
	void testIteratorNext() {
		for (int i = 0; i < list.size(); i++) {
			int data = ity.next();
			if(data != i) {
				equals = false;
				break;
			}
		}
		assertTrue(equals);
	}
	
	@Test
	void testIteratorRemoveStart() {
		ity.next();
		ity.remove();
		assertEquals(1, (int)list.getFirst());

	}
	
	@Test
	void testIteratorRemove() {
		for (int i = 0; i < list.size() / 2; i++) {
			ity.next();
		}
		ity.remove();
		assertEquals(10, (int)list.get(9));
	}
	
	@Test
	void testIteratorRemoveAll() {
		Iterator<Integer> ity2 = smallList.iterator();
		ity2.next();
		ity2.remove();
		ity2.next();
		ity2.remove();
		ity2.next();
		ity2.remove();
		assertEquals(0,smallList.size());
	}
	
	@Test
	void testIteratorRemoveIncorrectly() {
		Iterator<Integer> ity2 = smallList.iterator();
		assertThrows(IllegalStateException.class, () -> ity2.remove());
	}
	
	@Test
	void testIteratorEmptyList() {
		for(Integer test : emptyList) {
			test++;
		}
	}
	
	@Test
	void testIteratorTestFirst() {
		Iterator<Integer> ity2 = smallList.iterator();
		assertEquals(0,(int)ity2.next());
	}
	
	
}

package assign09;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hash table that uses double hashing indexable by keys that never has a load
 * factor greater than 0.75.
 *
 * @param <K> - the type of keys
 * @param <V> - the type of values
 *
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-07-09
 */
public class HashTable<K, V> implements Map<K, V> {

	private ArrayList<MapEntry<K, V>> backingArray;
	private boolean[] deletedItems;
	private int size;
	private int capacityIndex;
	private int load; // Size + deleted elements still in there
	private int collisions;
	private static final int[] primeCapacities = { 0, 101, 211, 431, 863, 1733, 3467, 6947, 13901, 27803, 55609, 111227,
			222461, 444929, 889871, 1779761 };
		
	/**
	 * Creates a new empty hash table.
	 */
	public HashTable() {
		growArray(); // First length is 0, so it will grow to 101
		collisions = 0;
	}

	/**
	 * Removes all mappings from this map.
	 * 
	 * O(table length)
	 */
	@Override
	public void clear() {
		int capacity = primeCapacities[capacityIndex];
		for(int i = 0; i < capacity; i++) {
			backingArray.set(i, null);
		}
		deletedItems = new boolean[capacity];
		
		size = 0;
		load = 0;
		collisions = 0;
	}

	/**
	 * Determines whether this map contains the specified key.
	 * 
	 * O(1)
	 * 
	 * @param key - the key being searched for
	 * @return true if this map contains the key, false otherwise
	 */
	@Override
	public boolean containsKey(K key) {
		int index = getIndex(key);
		return !deletedItems[index] && backingArray.get(index) != null;
	}

	/**
	 * Determines whether this map contains the specified value.
	 * 
	 * O(table length)
	 * 
	 * @param value - the value being searched for
	 * @return true if this map contains one or more keys to the specified value,
	 *         false otherwise
	 */
	@Override
	public boolean containsValue(V value) {
		int capacity = primeCapacities[capacityIndex];
		for(int i = 0; i < capacity; i++) {
			MapEntry<K, V> entry = backingArray.get(i);
			if(entry != null && !deletedItems[i] && entry.getValue().equals(value)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Returns a list view of the mappings contained in this map, where the ordering of 
	 * mappings in the list is insignificant.
	 * 
	 * O(table length)
	 * 
	 * @return a list containing all mappings (i.e., entries) in this map
	 */
	@Override
	public List<MapEntry<K, V>> entries() {
		ArrayList<MapEntry<K, V>> entries = new ArrayList<>();
		int capacity = primeCapacities[capacityIndex];
		for (int i = 0; i < capacity; i++) {
			MapEntry<K, V> entry = backingArray.get(i);
			if(entry != null && !deletedItems[i]) {
				entries.add(entry);
			}
		}
		return entries;
	}

	/**
	 * Gets the value to which the specified key is mapped.
	 * 
	 * O(1)
	 * 
	 * @param key - the key for which to get the mapped value
	 * @return the value to which the specified key is mapped, or null if this map
	 *         contains no mapping for the key
	 */
	@Override
	public V get(K key) {
		int index = getIndex(key);
		MapEntry<K,V> entry = backingArray.get(index);
		return entry != null && !deletedItems[index] ? entry.getValue() : null;
	}

	/**
	 * Determines whether this map contains any mappings.
	 * 
	 * O(1)
	 * 
	 * @return true if this map contains no mappings, false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Associates the specified value with the specified key in this map.
	 * (I.e., if the key already exists in this map, resets the value; 
	 * otherwise adds the specified key-value pair.)
	 * 
	 * O(1)
	 * 
	 * @param key - the key for which to update the value (if exists)
	 *              or to be added to the table
	 * @param value - the value to be mapped to the key
	 * @return the previous value associated with key, or null if there was no
	 *         mapping for key
	 */
	@Override
	public V put(K key, V value) {
		if(getLoadFactor() >= 0.75) { // Table must stay under load factor of 0.75
			growArray();
		}
		
		int index = getIndex(key);
		MapEntry<K,V> previousEntry = backingArray.get(index);

		if(previousEntry == null) { // If key has not been added before
			load++;
			size++;
		}
		else if(deletedItems[index]) { // If key was added before but deleted
			size++;
			previousEntry = null;
		}
		
		// Set key value pair to new value in hash table
		backingArray.set(index, new MapEntry<K,V>(key, value));
		deletedItems[index] = false;
		return previousEntry != null ? previousEntry.getValue() : null;
	}

	/**
	 * Removes the mapping for a key from this map if it is present.
	 * 
	 * O(1)
	 *
	 * @param key - the key to be removed
	 * @return the previous value associated with key, or null if there was no
	 *         mapping for key
	 */
	@Override
	public V remove(K key) {
		int index = getIndex(key);
		if(!deletedItems[index]) { // Delete if not deleted before
			size--;
			deletedItems[index] = true; 
			MapEntry<K,V> previousEntry = backingArray.get(index);
			return previousEntry != null ? previousEntry.getValue() : null; 
		}
		return null; // This item was already deleted
	}

	/**
	 * Determines the number of mappings in this map.
	 * 
	 * O(1)
	 * 
	 * @return the number of mappings in this map
	 */
	@Override
	public int size() {
		return size;
	}
	
	/**
	 * Approximately doubles the size of the HashTable to the nearest prime number.
	 */
	private void growArray() {
		int previousCapacity = primeCapacities[capacityIndex];
		ArrayList<MapEntry<K, V>> oldBackingArray = backingArray;
		capacityIndex++;
		
		// Creates and sets-up the new backingArray
		int newCapacity = primeCapacities[capacityIndex];
		backingArray = new ArrayList<>(newCapacity);
		for(int i = 0; i < newCapacity; i++) {
			backingArray.add(null);
		}
		
		// Reinserts non delted key value pairs
		load = 0;
		for (int i = 0; i < previousCapacity; i++) {
			MapEntry<K, V> entry = oldBackingArray.get(i);
			if(entry != null && !deletedItems[i]) {
				backingArray.set(getIndex(entry.getKey()), entry);
				load++;
			}
		}
		
		// Reset deleted tags
		deletedItems = new boolean[newCapacity];
	}
		
	/**
	 * Returns the load factor of the HashTable.
	 * 
	 * @return percentage the HashTable is filled 
	 */
	private double getLoadFactor() {
		return load / (double)primeCapacities[capacityIndex];
	}
	
	/**
	 * returns the total number of collisions this hashtable has gotten.
	 * 
	 * @return the number of collisions
	 */
	public int getCollisions() {
		return collisions;
	}
	
	/**
	 * Gets the index in the backing array for a given key using double hashing.
	 * 
	 * @param key - MapEntry's key value
	 * @return key's index in backing array
	 */
	private int getIndex(K key) {
		if(key == null) {
			throw new NullPointerException("Key cannot be null!");
		}
		
		int capacity = primeCapacities[capacityIndex];
		int startIndex = Math.abs(key.hashCode()) % capacity;
		int stepSize = 97 - Math.abs(key.hashCode()) % 97; // 97 is prime

		// Find correct index for key
 		int index = startIndex;
		MapEntry<K,V> checkEntry = backingArray.get(startIndex);
		while (checkEntry != null && !checkEntry.getKey().equals(key)) {
			index = (index + stepSize) % capacity;
			checkEntry = backingArray.get(index);
			collisions++;
		}
		return index;
	}
}

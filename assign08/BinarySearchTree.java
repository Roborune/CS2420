package assign08;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A generic Binary Search Tree implementation of a SortedSet.
 * 
 * @author Roanan Hammons
 * @version 2025-12-27
 * @param <T> the type of elements maintained by this tree; must be Comparable
 */
public class BinarySearchTree<T extends Comparable<? super T>> implements SortedSet<T> {

    private Node<T> root;
    private int size;

    /**
     * Constructs an empty BinarySearchTree.
     */
    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Searches for the node containing the item or the last node visited if not found.
     * 
     * @param item the item to search for
     * @return the node containing the item or the closest parent node if not found
     */
    public Node<T> binarySearch(T item) {
        Node<T> current = root;
        Node<T> parent = null;

        while (current != null) {
            int cmp = item.compareTo(current.getData());
            if (cmp == 0)
                return current; // Found exact match
            else if (cmp < 0) {
                parent = current;
                current = current.getLeft();
            } else {
                parent = current;
                current = current.getRight();
            }
        }
        return parent; // Return closest parent if not found
    }

    /**
     * Searches for the exact node containing the given item.
     * 
     * @param item the item to find
     * @return the node containing the item or null if not found
     */
    private Node<T> getExactNode(T item) {
        Node<T> current = root;
        while (current != null) {
            int cmp = item.compareTo(current.getData());
            if (cmp == 0)
                return current;
            else if (cmp < 0)
                current = current.getLeft();
            else
                current = current.getRight();
        }
        return null;
    }

    /**
     * Adds the specified item to the tree if it is not already present.
     * 
     * @param item the item to add
     * @return true if the item was added, false if it was already present
     */
    @Override
    public boolean add(T item) {
        if (root == null) {
            root = new Node<>(item);
            size++;
            return true;
        }


        Node<T> parent = binarySearch(item);
        Node<T> newNode = new Node<>(item);
        int cmp = item.compareTo(parent.getData());

        if (cmp == 0) {
        	return false;
        }
        
        if (cmp < 0) {
            parent.setLeft(newNode);
        } else {
            parent.setRight(newNode);
        }
        newNode.setParent(parent);
        size++;
        return true;
    }

    /**
     * Adds all items from the given collection to the tree.
     * 
     * @param items the collection of items to add
     */
    @Override
    public void addAll(Collection<? extends T> items) {
        for (T item : items) {
            add(item);
        }
    }

    /**
     * Returns true if the specified item exists in the tree.
     * 
     * @param item the item to check for presence
     * @return true if item is present, false otherwise
     */
    @Override
    public boolean contains(T item) {
        return containsRecursive(item, root);
    }

    /**
     * Helper method to recursively check if an item exists starting from a given node.
     * 
     * @param item the item to find
     * @param node the node to start searching from
     * @return true if found, false otherwise
     */
    private boolean containsRecursive(T item, Node<T> node) {
        if (node == null)
            return false;

        int cmp = item.compareTo(node.getData());

        if (cmp == 0)
            return true;
        else if (cmp < 0)
            return containsRecursive(item, node.getLeft());
        else
            return containsRecursive(item, node.getRight());
    }

    /**
     * Removes the specified item from the tree if present.
     * 
     * @param item the item to remove
     * @return true if the item was removed, false if not found
     */
    @Override
    public boolean remove(T item) {
        Node<T> node = getExactNode(item);
        if (node == null) {
            return false;
        }

        if (node.getParent() == null) { // removing root
            if (size == 1) {
                clear();
            } else {
                root = root.remove();
                size--;
            }
            return true;
        } else {
            node.remove();
            size--;
        }

        return true;
    }

    /**
     * Returns the smallest (first) item in the tree.
     * 
     * @return the first item in sorted order
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T first() throws NoSuchElementException {
        if (size == 0) {
            throw new NoSuchElementException();
        }

        Node<T> position = root;
        while (position.getLeft() != null) {
            position = position.getLeft();
        }

        return position.getData();
    }

    /**
     * Returns the largest (last) item in the tree.
     * 
     * @return the last item in sorted order
     * @throws NoSuchElementException if the tree is empty
     */
    @Override
    public T last() throws NoSuchElementException {
        if (size == 0) {
            throw new NoSuchElementException();
        }

        Node<T> position = root;
        while (position.getRight() != null) {
            position = position.getRight();
        }

        return position.getData();
    }

    /**
     * Returns the number of elements in the tree.
     * 
     * @return the size of the tree
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Checks whether the tree is empty.
     * 
     * @return true if tree is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears the tree, removing all elements.
     */
    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Returns an iterator over the elements in this tree in ascending order.
     * 
     * @return an Iterator over the tree elements
     */
    @Override
    public Iterator<T> iterator() {
        return new SetIterator();
    }

    /**
     * Iterator class for in-order traversal of the tree.
     */
    private class SetIterator implements Iterator<T> {
        private Node<T> next;
        private Node<T> lastReturned = null;

        /**
         * Constructs the iterator, starting at the smallest element.
         */
        public SetIterator() {
            next = root;
            if (next != null) {
                while (next.getLeft() != null) {
                    next = next.getLeft();
                }
            }
        }

        /**
         * Checks if there is a next element in the traversal.
         * 
         * @return true if next element exists, false otherwise
         */
        @Override
        public boolean hasNext() {
            return next != null;
        }

        /**
         * Returns the next element in the in-order traversal.
         * 
         * @return the next element
         * @throws NoSuchElementException if no next element exists
         */
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = next;

            // Move next to in-order successor
            if (next.getRight() != null) {
                next = next.getRight();
                while (next.getLeft() != null) {
                    next = next.getLeft();
                }
            } else {
                Node<T> parent = next.getParent();
                while (parent != null && next == parent.getRight()) {
                    next = parent;
                    parent = parent.getParent();
                }
                next = parent;
            }

            return lastReturned.getData();
        }

        /**
         * Removes the last element returned by next() from the tree.
         * 
         * @throws IllegalStateException if next() has not been called or remove() already called
         */
        @Override
        public void remove() {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }

            BinarySearchTree.this.remove(lastReturned.getData());
            lastReturned = null;
        }
    }
}
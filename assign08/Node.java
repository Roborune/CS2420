package assign08;

/**
 * Node class for BinarySearchTree.
 * 
 * @param <T> the type of data stored; must be Comparable
 */
public class Node<T> {

    private T data;
    private Node<T> parent, left, right;

    /**
     * Constructs a Node with the specified data.
     * 
     * @param data the data to store in the node
     */
    public Node(T data) {
        this.data = data;
        this.parent = null;
        this.left = null;
        this.right = null;
    }

    /**
     * Returns the data stored in this node.
     * 
     * @return the data
     */
    public T getData() {
        return data;
    }

    /**
     * Returns the parent node.
     * 
     * @return the parent node or null if root
     */
    public Node<T> getParent() {
        return parent;
    }

    /**
     * Returns the left child node.
     * 
     * @return the left child node or null if none
     */
    public Node<T> getLeft() {
        return left;
    }

    /**
     * Returns the right child node.
     * 
     * @return the right child node or null if none
     */
    public Node<T> getRight() {
        return right;
    }

    /**
     * Sets the parent of this node.
     * 
     * @param parent the new parent node
     */
    public void setParent(Node<T> parent) {
        this.parent = parent;
    }

    /**
     * Sets the left child of this node.
     * 
     * @param left the new left child node
     */
    public void setLeft(Node<T> left) {
        this.left = left;
    }

    /**
     * Sets the right child of this node.
     * 
     * @param right the new right child node
     */
    public void setRight(Node<T> right) {
        this.right = right;
    }

    /**
     * Removes this node from the tree and returns the node that replaces it.
     * If this node has two children, its data is replaced by its in-order successor's data,
     * and the successor node is removed.
     * 
     * @return the node that replaces this node in the tree, or null if none
     */
    public Node<T> remove() {
        // Case: right child has a left child (successor deeper in right subtree)
        if (right != null && right.getLeft() != null) {
            Node<T> successor = right.getLeft();
            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }
            data = successor.data;

            // Remove successor
            if (successor.getRight() != null) {
                successor.getParent().setLeft(successor.getRight());
                successor.getRight().setParent(successor.getParent());
            } else {
                successor.getParent().setLeft(null);
            }
            return this;
        }

        // Case: right child is direct successor
        if (right != null) {
            data = right.data;

            if (right.getRight() != null) {
                right.getRight().setParent(this);
            }
            right = right.getRight();
            return this;
        }

        // Case: only left child
        if (left != null) {
            left.setParent(parent);
            return left;
        }

        // Case: leaf node
        if (parent != null) {
            if (parent.getLeft() == this) {
                parent.setLeft(null);
            } else if (parent.getRight() == this) {
                parent.setRight(null);
            }
        }
        return null;
    }

    /**
     * Returns the height of the subtree rooted at this node.
     * 
     * @return the height (number of edges on longest path to leaf)
     */
    public int height() {
        return heightOf(this);
    }

    /**
     * Helper method to recursively compute the height of a subtree.
     * 
     * @param node the root node of the subtree
     * @return the height of the subtree or -1 if node is null
     */
    private static <T> int heightOf(Node<T> node) {
        if (node == null)
            return -1;

        return Math.max(heightOf(node.left), heightOf(node.right)) + 1;
    }
}
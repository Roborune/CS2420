package assign07;

import java.util.LinkedList;
import java.util.List;

/**
 * This class is a generic class to create a Vertex that is used in a
 * SparseGraph.
 * 
 * @author Roanan Hammons and Jack Velenchik
 * @version 2025-12-25
 * 
 */
public class Vertex<T> {

	private T data;
	private boolean checked;
	private LinkedList<Vertex<T>> adjacent;
	private Vertex<T> previous;
	private int indegree;

	/**
	 * Constructor for a Vertex. All the edges of this Vertex are stored in a
	 * LinkedList.
	 * 
	 * @param data - data for that Vertex
	 */
	public Vertex(T data) {
		this.data = data;
		this.adjacent = new LinkedList<Vertex<T>>();
		this.previous = null;
		this.indegree = 0;
	}

	/**
	 * Adds an edge to the vertex called on.
	 * 
	 * @param destination - Vertex to make an edge towards
	 */
	public void addEdge(Vertex<T> destination) {
		adjacent.addLast(destination);
	}

	/**
	 * Getter for all the edges that Vertex has.
	 * 
	 * @return - List of edges
	 */
	public List<Vertex<T>> getEdges() {
		return adjacent;
	}

	/**
	 * Getter for the data stored in the Vertex.
	 * 
	 * @return - data stored in the Vertex
	 */
	public T getData() {
		return data;
	}

	/**
	 * Boolean for if that Vertex has been checked.
	 * 
	 * @return - boolean if Vertex has been checked
	 */
	public boolean getChecked() {
		return checked;
	}

	/**
	 * Setter for the checked data.
	 * 
	 * @param bool - boolean to set checked to
	 */
	public void setChecked(boolean bool) {
		this.checked = bool;
	}

	/**
	 * Sets the previous Vertex.
	 * 
	 * @param previou s- previous Vertex
	 */
	public void setPrevious(Vertex<T> previous) {
		this.previous = previous;
	}

	/**
	 * Getter for the previous Vertex.
	 * 
	 * @return - previous Vertex
	 */
	public Vertex<T> getPrevious() {
		return previous;
	}

	/**
	 * Adds and indegree for that Vertex.
	 * 
	 * @param value - value of indegree
	 */
	public void addIndegree(int value) {
		indegree += value;
	}

	/**
	 * Resets the indegree back to 0.
	 */
	public void resetIndegree() {
		indegree = 0;
	}

	/**
	 * Getter for an indegree.
	 * 
	 * @return - indegree of that Vertex.
	 */
	public int getIndegree() {
		return indegree;

	}

}

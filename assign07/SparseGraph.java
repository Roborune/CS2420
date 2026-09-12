package assign07;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/**
 * This class contains methods to act on a generic, directed, un-weighted, and
 * sparse graph.
 * 
 * @author Roanan Hammons and Jack Velenchik
 * @version 2025-12-25
 * 
 */
public class SparseGraph<T> {
	private HashMap<T, Vertex<T>> vertices;

	/**
	 * Constructor for a sparseGraph that is backed by an ArrayList.
	 */
	public SparseGraph() {
		this.vertices = new HashMap<T, Vertex<T>>();
	}

	/**
	 * Creates a vertex with the given data
	 * 
	 * @param data - generic data
	 */
	public void addVertex(T data) {
		vertices.put(data, new Vertex<T>(data));
	}

	/**
	 * Using the data of the source and the data of the destination creates an edge.
	 * if source or edge is not within graph adds it.
	 * 
	 * @param source      - source vertex data
	 * @param destination - destination vertex data
	 */
	public void addEdge(T source, T destination) {

		// Adds vertex if its not already in the graph
		if (!hasVertex(source)) {
			addVertex(source);
		}

		// adds targeted vertex if its not in the graph, does not add if destination is
		// null
		if (destination != null) {
			if (!hasVertex(destination)) {
				addVertex(destination);
			}

			// adds edge to vertex
			vertices.get(source).addEdge(vertices.get(destination));
		}

	}

	/**
	 * Checks to see if there is a vertex in the graph.
	 * 
	 * @param data - key value of the vertex
	 * @return boolean if vertex is found
	 */
	public boolean hasVertex(T data) {
		return vertices.containsKey(data);
	}

	/**
	 * Driver method for depthFirstSearch.
	 * 
	 * @param source      - data of the starting vertex
	 * @param destination - data of the wanted vertex
	 * @throw IllegalArgumentException - if source is not found in graph
	 */
	public boolean depthFirstSearch(T source, T destination) {
		if (!hasVertex(source)) {
			throw new IllegalArgumentException("Source not within graph");
		}
		resetVertices();
		return dfsHelper(vertices.get(source), destination);
	}

	/**
	 * A DepthFirstSearch method determining if you can find a vertex from a
	 * starting position
	 * 
	 * @param source      - starting vertex
	 * @param destination - data of the destinations vertex
	 */
	private boolean dfsHelper(Vertex<T> current, T destination) {
		if (current.getData().equals(destination)) {
			return true;
		}

		current.setChecked(true);

		for (Vertex<T> neighbor : current.getEdges()) {
			if (!neighbor.getChecked()) {
				if (dfsHelper(neighbor, destination)) {
					return true;
				}
			}
		}

		return false;
	}

	/**
	 * Performs breadthFirstSearch method to find the shortest path between source
	 * and destination.
	 * 
	 * @param source      - data of the starting vertex for BFS
	 * @param destination - data of the destinations vertex
	 * @throws IllegalArgumentException - if the source or destination is not in the graph
	 * @return - shortest list of vertices that connect source and destination
	 */
	public List<T> breadthFirstSearch(T source, T destination) {
		if (!hasVertex(source) || !hasVertex(destination)) {
		    throw new IllegalArgumentException("Source or Destination not in graph");
		}

		LinkedList<T> path = new LinkedList<>();
		Vertex<T> position = null;
		path.addFirst(source);

		resetVertices();
		
		// loops through graph using queue
		while (path.size() > 0) {
			position = vertices.get(path.removeLast());
			position.setChecked(true);

			// loops through edges
			for (Vertex<T> adjacent : position.getEdges()) {
				if (!adjacent.getChecked()) {
					adjacent.setPrevious(position);
					path.addFirst(adjacent.getData());

					// destination found build and return path
					if (adjacent.getData().equals(destination)) {
						path.clear();
						path.addLast(adjacent.getData());

						while (adjacent.getPrevious() != null) {
							path.addFirst(adjacent.getPrevious().getData());
							adjacent = adjacent.getPrevious();
						}
						return path; // needs to return data
					}
				}
			}
		}
		// Throws if destination is not found
		throw new IllegalArgumentException("Destination not found");
	}

	/**
	 * Performs topological sort on a DAG. This will throw an exception if the graph
	 * is not a DAG.
	 * 
	 * @throws IllegalArgumentException - if the graph is not a DAG.
	 * @return - a list with all vertices sorted in topological ordering
	 */
	public List<T> topoSort() {
		LinkedList<Vertex<T>> queue = new LinkedList<>();
		LinkedList<T> topSorted = new LinkedList<>();
		Vertex<T> position;
		setIndegrees();

		// queues all vertices with indegree of 0
		for (Vertex<T> vertex : vertices.values()) {
			if (vertex.getIndegree() == 0) {
				queue.addFirst(vertex);
				vertex.setChecked(true);
			}
		}

		// Throws if no vertices with indegree 0 exist
		if (queue.size() == 0) {
			throw new IllegalArgumentException("No vertex with indegree 0 exists");
		}

		// sorts given graph using topological sort
		while (queue.size() > 0) {
			position = queue.removeLast();

			topSorted.addLast(position.getData());
			for (Vertex<T> adjacent : position.getEdges()) {
				adjacent.addIndegree(-1);

				if (adjacent.getChecked()) {
					throw new IllegalArgumentException("Cannot be a cyclic graph");
				}
				if (!adjacent.getChecked() && adjacent.getIndegree() == 0) {
					adjacent.setChecked(true);
					queue.addFirst(adjacent);
				}

			}
		}
		return topSorted;
	}

	/**
	 * resets Vertex private variables on vertices.
	 */
	public void resetVertices() {
		for (Vertex<T> vertex : vertices.values()) {
			vertex.setChecked(false);
			vertex.setPrevious(null);
		    vertex.resetIndegree();

		}
	}

	/**
	 * sets the indegrees of a all vertices to the correct amount, and then calls
	 * resetVerticies.
	 */
	public void setIndegrees() {
		resetVertices();
		for (Vertex<T> vertex : vertices.values()) {
		    for (Vertex<T> neighbor : vertex.getEdges()) {
		        neighbor.addIndegree(1);
		    }
		}
	}
}

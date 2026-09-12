package assign07;

import java.util.List;

/**
 * This class contains methods to create a graph back by a hashMap and common
 * methods on vertices .
 * 
 * @author Roanan Hammons and Jack Velenchik
 * @version 2025-12-25
 * 
 */
public class GraphUtility<T> {

	/**
	 * This method determines if two vertices  are connected.
	 * 
	 * @param <T>          - Type of data for Vertex
	 * @param sources      - List of all vertices 
	 * @param destinations - List of edges
	 * @param srcData      - The data of the starting Vertex
	 * @param dstData      - The data of the destination Vertex
	 * @throws IllegalArgumentException - if source or destination are not in the
	 *        graph.
	 * @return boolean of connection.
	 */
	public static <T> boolean areConnected(List<T> sources, List<T> destinations, T srcData, T dstData) {
		GraphUtility<T> utility = new GraphUtility<>();
		SparseGraph<T> graph = utility.createGraph(sources, destinations);

		if (!utility.hasVertices(graph, srcData, dstData)) {
			throw new IllegalArgumentException();
		}

		return graph.depthFirstSearch(srcData, dstData);
	}

	/**
	 * This will find the shortest path between verticies.
	 * 
	 * @param <T>          - Type of data for Vertex
	 * @param sources      - List of all Verticies
	 * @param destinations - List of edges
	 * @param srcData      - The data of the starting Vertex
	 * @param dstData      - The data of the destination Vertex
	 * @throws IllegalArgumentException - if source is not found in graph
	 * @return list of data in shortest path
	 */
	public static <T> List<T> shortestPath(List<T> sources, List<T> destinations, T srcData, T dstData) {
		GraphUtility<T> utility = new GraphUtility<>();
		SparseGraph<T> graph = utility.createGraph(sources, destinations);

		if (!utility.hasVertices(graph, srcData, dstData)) {
			throw new IllegalArgumentException();
		}

		return graph.breadthFirstSearch(srcData, dstData);
	}

	/**
	 * This method returns a list of all Vertex data points in topological sorting.
	 * 
	 * @param <T>          - Type of data for Vertex
	 * @param sources      - List of all Verticies
	 * @param destinations - List of edges.
	 * @return List of all Vertex data points in topological sorting
	 */
	public static <T> List<T> sort(List<T> sources, List<T> destinations) {
		GraphUtility<T> utility = new GraphUtility<>();
		SparseGraph<T> graph = utility.createGraph(sources, destinations);

		return graph.topoSort();
	}

	/**
	 * This creates a graph where each vertex can only have one edge at most.
	 * 
	 * @param <T>          - Type of data for Vertex
	 * @param sources      - List of all Verticies
	 * @param destinations - List of edges.
	 * @throws IllegalArgumentException - if the sources list is a different size
	 *        than the destination list.
	 * @return - graph with verticies and edges.
	 */
	public SparseGraph<T> createGraph(List<T> sources, List<T> destinations) {
		if (sources.size() != destinations.size()) {
			throw new IllegalArgumentException();
		}

		SparseGraph<T> graph = new SparseGraph<>();
		int i = 0;
		for (T source : sources) {
			T adjacent = destinations.get(i);
			graph.addEdge(source, adjacent);
			i++;
		}

		return graph;
	}

	/**
	 * This checkes wether the source and destination exist in the graph.
	 * 
	 * @param graph       - graph with verticies
	 * @param source      - vertex to check
	 * @param destination - vertex to check
	 * @return boolean - if both source and destination are in graph
	 */
	public boolean hasVertices(SparseGraph<T> graph, T source, T destination) {
		return graph.hasVertex(source) && graph.hasVertex(destination);
	}

}

package assign07;

import java.util.Random;

import timing.TimingExperiment;

/**
 * Experiment to measure the running time of topological sort for random acyclic
 * sparse graphs with a range of vertex counts.
 *
 * @author CS 2420 course staff
 * @version February 27, 2025
 */
public class DFSSparseTimingExperiment extends TimingExperiment {
    private static String problemSizeDescription = "vertexCount";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 50;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 100;

    private final Random rng = new Random();

    private SparseGraph<Integer> RandomGraph;
    private int halfwayPoint;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new DFSSparseTimingExperiment();
        timingExperiment.printResults();
    }

    public DFSSparseTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    /**
     * Setup experiment for problemSize by generating a sparse acyclic random graph.
     * 
     * @param problemSize - number of vertices
     */
    protected void setupExperiment(int problemSize) {
    	// V = {0, 1, ..., problemSize - 1}
    	RandomGraph = new SparseGraph<Integer>();
    	   	
    	// |E| = 2 * problemSize
        for(int i = 0; i < 2 * problemSize; i++) { // sparse graph
        	// Add random edge between two random vertices.
        	int sourceVertexData = rng.nextInt(i+1);
        	int destinationVertexData = rng.nextInt(0, problemSize-1);
        	halfwayPoint = problemSize/2;
        	RandomGraph.addEdge(sourceVertexData, destinationVertexData);
        }  
    }

    /**
     * Run the topoSort method.
     */
    protected void runComputation() {
    	RandomGraph.depthFirstSearch(0,halfwayPoint);
    }
}
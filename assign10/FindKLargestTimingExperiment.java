package assign10;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import timing.TimingExperiment;

/**
*
* @author Modified by Roanan
* @version Don't want to keep updating this
*/
public class FindKLargestTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 20;
    
	private List<Integer> findKLargest;
	private int size;
	private Random rng;
    
    public static void main(String[] args) {
        FindKLargestTimingExperiment timingExperiment = new FindKLargestTimingExperiment();
        timingExperiment.printResults();
    }

    public FindKLargestTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

	/**
	 * Creates an empty BST and generates an ArrayList with problemSize random integers in 
	 * permuted order, with each element unique.
	 * 
	 * @param problemSize - the number of integers to fill the ArrayList
	 */
    protected void setupExperiment(int problemSize) {
    	rng = new Random(100);
    	size = problemSize;
    	findKLargest = new ArrayList<>(problemSize);
		for(int i = 0; i < problemSize; i++) {
			findKLargest.add(rng.nextInt(0, problemSize));
		}
    }
    
	/**
	 * Runs the addAll method for the BST.
	 */
    protected void runComputation() {
//    	FindKLargest.findKLargestHeap(findKLargest, size); // Ours
    	FindKLargest.findKLargestSort(findKLargest, size); // Java

    }
}
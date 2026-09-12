package assign10;


import java.util.Random;

import timing.TimingExperiment;

/**
*
* @author Modified by Roanan
* @version Don't want to keep updating this
*/
public class BinaryMaxHeapTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 20;
    
	private BinaryMaxHeap<Integer> binaryHeap;
	private Random rng;
    
    public static void main(String[] args) {
        BinaryMaxHeapTimingExperiment timingExperiment = new BinaryMaxHeapTimingExperiment();
        timingExperiment.printResults();
    }

    public BinaryMaxHeapTimingExperiment() {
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
    	binaryHeap = new BinaryMaxHeap<>();
		for(int i = 0; i < problemSize; i++) {
			binaryHeap.add(rng.nextInt(0, problemSize));
		}
    }
    
	/**
	 * Runs the addAll method for the BST.
	 */
    protected void runComputation() {
        binaryHeap.peek();
//        binaryHeap.extract();
//        binaryHeap.add(binaryHeap.size()/2);
    }
}
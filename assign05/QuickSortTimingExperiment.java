package assign05;

import java.util.List;
import java.util.Random;
import timing.TimingExperiment;

/**
 *
 * @author Stolen by Roanan
 * @version 2025-12-05
 */
public class QuickSortTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "setSize";
    private static int problemSizeMin = 100;
    private static int problemSizeCount = 300;
    private static int problemSizeStep = 100;
    private static int experimentIterationCount = 20;

    private List<Integer> list;

    private Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new QuickSortTimingExperiment();
        timingExperiment.printResults();
    }

    public QuickSortTimingExperiment() {
        super(
            problemSizeDescription,
            problemSizeMin,
            problemSizeCount,
            problemSizeStep,
            experimentIterationCount
        );
    }

    /**
     * 
     */
	@Override
	protected void setupExperiment(int problemSize) {
//		list = ListSorter.generatePermuted(problemSize);
//		list = ListSorter.generateAscending(problemSize);
		list = ListSorter.generateDescending(problemSize);

	}

    /**
     * 
     */
    @Override
    protected void runComputation() {
    	// FirstPivotChooser
    	// MedianOfThreePivotChooser
    	// RandomPivotChooser
		ListSorter.quicksort(list, new MedianOfThreePivotChooser<>());
    }
}

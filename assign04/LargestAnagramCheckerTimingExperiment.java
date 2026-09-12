package assign04;

import java.util.Random;
import timing.TimingExperiment;

/**
 *
 * @author Stolen by Roanan
 * @version 2025-06-05
 */
public class LargestAnagramCheckerTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "setSize";
    private static int problemSizeMin = 100;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 100;
    private static int experimentIterationCount = 20;

    private String[] array;

    private Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new LargestAnagramCheckerTimingExperiment();
        timingExperiment.printResults();
    }

    public LargestAnagramCheckerTimingExperiment() {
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
		array = new String[problemSize];

		for (int i = 0; i < problemSize; i++) {
			String string = "";
			int length = rng.nextInt(1, 7);
			for (int j = 0; j <= length; j++) {
				string += (char) rng.nextInt(97, 123); // 97-122 is lower-case char ASCII range
			}
			array[i] = string;
		}

	}

    /**
     * 
     */
    @Override
    protected void runComputation() {
    	AnagramChecker.getLargestAnagramGroup(array);
    }
}

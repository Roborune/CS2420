package assign04;

import java.util.Random;
import timing.TimingExperiment;

/**
 *
 * @author Stolen by Roanan
 * @version 2025-06-05
 */
public class AreAnagramCheckerTimingExperiment2 extends TimingExperiment {

    private static String problemSizeDescription = "setSize";
    private static int problemSizeMin = 100;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 100;
    private static int experimentIterationCount = 20;

    private String string;

    private Random rng = new Random();

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new AreAnagramCheckerTimingExperiment2();
        timingExperiment.printResults();
    }

    public AreAnagramCheckerTimingExperiment2() {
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
		string = "";
		for (int i = 0; i <= problemSize; i++) {
			string += (char) rng.nextInt(97, 123);
		}
	}

    /**
     * 
     */
    @Override
    protected void runComputation() {
        AnagramChecker.areAnagrams(string,string);
    }
}

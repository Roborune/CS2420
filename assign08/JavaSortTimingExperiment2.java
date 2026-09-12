package assign08;

import java.util.ArrayList;
import java.util.Collections;

import timing.ArrayListGenerator;
import timing.TimingExperiment;

/**
 * Experiment to measure the running times of Java's Collections.sort method
 * on a duplicate-free, permuted list of integers.
 */
class JavaSortTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "element count";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 50;

    protected ArrayList<Integer> elements;

    public static void main(String[] args) {
        TimingExperiment timingExperiment = new JavaSortTimingExperiment();
        timingExperiment.printResults();
    }

    public JavaSortTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    protected void setupExperiment(int problemSize) {
        elements = ArrayListGenerator.generatePermutedArrayListWithoutDuplicates(problemSize);
    }

    protected void runComputation() {
        Collections.sort(elements);
    }
}

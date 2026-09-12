package assign09;

import java.util.HashMap;

import timing.TimingExperiment;

/**
 *
 * @author Stolen by Roanan
 * @version Dont really care
 */
public class JavaHashTableTimingExperiment extends TimingExperiment {

    private static String problemSizeDescription = "Hash";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 20;
    
    private HashMap<String, Integer> table;
    private String key;
    

    public static void main(String[] args) {
    	TimingExperiment timingExperiment = new JavaHashTableTimingExperiment();
    	timingExperiment.printResults();
    	System.out.println("Test Complete");
    }

    public JavaHashTableTimingExperiment() {
        super(
            problemSizeDescription,
            problemSizeMin,
            problemSizeCount,
            problemSizeStep,
            experimentIterationCount
        );
    }


	@Override
	protected void setupExperiment(int problemSize) {

		table = new HashMap<>();
		for(int i = 0; i < problemSize; i++) {
			key = "String " + i;
			
			table.put(key, null);
		}
		
	}

    @Override
    protected void runComputation() {
    	table.put(key+1, null);
    }
    
}

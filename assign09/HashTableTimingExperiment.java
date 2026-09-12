package assign09;

/**
 *
 * @author Stolen by Roanan
 * @version Dont really care
 */
public class HashTableTimingExperiment extends CollisionExperiment {

    private static String problemSizeDescription = "Hash";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 20;
    
    private HashTable<String, Integer> table;
    private String key;
    

    public static void main(String[] args) {
    	CollisionExperiment collisionExperiment = new HashTableTimingExperiment();
    	collisionExperiment.printResults();
    	System.out.println("Test Complete");
    }

    public HashTableTimingExperiment() {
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

		table = new HashTable<>();
		for(int i = 0; i < problemSize; i++) {
			key = "String " + i;
			
			table.put(key, null);
		}
		
	}

    @Override
    protected void runComputation() {
    	table.put(key+1, null);
    }
    
    @Override
    protected int getCollisionCount() {
        return table.getCollisions();
    }
}

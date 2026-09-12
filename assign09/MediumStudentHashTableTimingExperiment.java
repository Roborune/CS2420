package assign09;

/**
 *
 * @author Stolen by Roanan
 * @version Dont really care
 */
public class MediumStudentHashTableTimingExperiment extends CollisionExperiment {

    private static String problemSizeDescription = "Hash";
    private static int problemSizeMin = 1000;
    private static int problemSizeCount = 100;
    private static int problemSizeStep = 1000;
    private static int experimentIterationCount = 20;
    
    private HashTable<StudentMediumHash, Integer> table;
    private String first, last;
    private int uid;
    

    public static void main(String[] args) {
    	CollisionExperiment collisionExperiment = new MediumStudentHashTableTimingExperiment();
    	collisionExperiment.printResults();
    	System.out.println("Test Complete");

    }

    public MediumStudentHashTableTimingExperiment() {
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
			uid = i;
			first = "first " + i;
			last = "last " + i;
			
			table.put(new StudentMediumHash(uid,first,last), null);
		}
		
	}

  
    @Override
    protected void runComputation() {
    	table.put(new StudentMediumHash(uid+1,"Human","Man"), null);
    }
    
    @Override
    protected int getCollisionCount() {
        return table.getCollisions();
    }
}

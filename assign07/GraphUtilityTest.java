package assign07;

import java.util.LinkedList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GraphUtilityTest {

	private GraphUtility<Integer> utility;
	private LinkedList<Integer> source , dist; 

	@BeforeEach
	void setup() {
		
		utility = new GraphUtility<>();
		source = new LinkedList<>();
		dist = new LinkedList<>();
		
		for (int i = 1; i <= 4; i++) {
			source.add(i);
		}
		dist.add(2); // 1
		dist.add(3); // 2
		dist.add(4); // 3
		dist.add(2); // 4


	
	}
	
	
    @SuppressWarnings("static-access")
	@Test
    void test() {
   
		System.out.println(source.toString());
		System.out.println(dist.toString());
		
//    	System.out.println("topo:" + utility.sort(source, dist).toString());
//    	System.out.println("shortestPath: " + utility.shortestPath(source, dist,2,5).toString());
    	System.out.println("Are they connected?: " + utility.areConnected(source, dist, 2, 1));

    }

}

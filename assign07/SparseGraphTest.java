package assign07;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SparseGraphTest<T> {

    private SparseGraph<Integer> graph;

    private List<Integer> list;

    @BeforeEach
    void setUp() {
        graph = new SparseGraph<>();

        
       
        
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        graph.addVertex(-999);
        
        graph.addEdge(1, 2);
        graph.addEdge(2, -999);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        



    }

    @Test
    void test() {
    	list = new LinkedList<>();
    	list.addLast(1);
    	list.addLast(2);
    	list.addLast(3);
    	list.addLast(4);

    	assertEquals(list ,graph.breadthFirstSearch(1, 4));
    }

    @Test
    void test2() {
    	assertTrue(graph.depthFirstSearch(1, 4));
    }
    
//    @Test
//    void test3() {
//    	assertEquals(null,graph.topoSort());
//    }
    
    

}

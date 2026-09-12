package assign08;


import java.util.Iterator;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BinarySearchTreeTest {

	private BinarySearchTree<Integer> tree;
	private Random rng = new Random();
	Iterator<Integer> ity;
	
	@BeforeEach
	void setUp() {
		tree = new BinarySearchTree<>();
		
		tree.add(100);
		for (int i = 0; i < 100; i++) {
			tree.add(rng.nextInt(200));
//			tree.add(i);
		}
		ity = tree.iterator();

		System.out.println("adding \"successful\"");
	}
	
	

//	@Test
//	void remove() {
//		int size = tree.size();
//		System.out.println(tree.size());
//
//		tree.remove(0);
//		System.out.println(tree.contains(0));
//		size--;
//		
//		while(size > 0) {
//			System.out.println("next: "+ity.next());
//			size--;
//		}
//
//	}
	
	@Test
	void test() {
		
		while(ity.hasNext()) {
			System.out.println("next: "+ity.next());
		}
	}
	
//	@Test
//	void testtest() {
//		 BinarySearchTree<Integer> bst = new BinarySearchTree<>();
//
//	        // Create a tree with a node that has a right bend:
//	        //         20
//	        //        /  \
//	        //      10    30
//	        //            / \
//	        //          25   40
//	        //            \
//	        //            27
//
//	        bst.add(20);
//	        bst.add(10);
//	        bst.add(30);
//	        bst.add(25);
//	        bst.add(27);
//	        bst.add(40);
//
//	        System.out.println("In-order before removing 30:");
//	        printInOrder(bst);
//
//	        boolean removed = bst.remove(30);
//	        System.out.println("\nRemoved 30: " + removed);
//
//	        System.out.println("\nIn-order after removing 30:");
//	        printInOrder(bst);
//	}
//	
//	public static void printInOrder(BinarySearchTree<Integer> bst) {
//        for (Integer val : bst) {
//            System.out.print(val + " ");
//        }
//        System.out.println();
//    }
//
}

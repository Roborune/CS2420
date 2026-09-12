package assign01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This tester class assesses the correctness of the Matrix and Vector classes.
 * 
 * IMPORTANT NOTE: The tests provided to get you started rely heavily on a
 * correctly implemented equals method. Be careful of false positives (i.e.,
 * tests that pass because your equals method incorrectly returns true).
 * 
 * @author CS 2420 course staff & Roanan Hammons
 * @version 2025-5-13
 */
class MatrixVectorTest {

	private Matrix squareMat, twoFiveMat, twoTwoMat, identityMat;
	private Vector threeVec, fiveVec, twoVec;

	@BeforeEach
	void setUp() throws Exception {
		// Creates a 3x3 matrix
		squareMat = new Matrix(new double[][] { { 1, 2, 3 }, { 7, 8, 9 }, { 4, 5, 6 } });
		// Creates a 2x5 matrix
		twoFiveMat = new Matrix(new double[][] { { -4, 7, 1, 0, 2 }, { 6, 3, 9, 1, 5 } });
		// Creates a 2x2 matrix
		twoTwoMat = new Matrix(new double[][] { { 1.7, -22.4 }, { 2.718, 55 } });
		// Creates a 5x5 identity matrix
		identityMat = new Matrix(new double[][] { { 1, 0, 0, 0, 0 }, { 0, 1, 0, 0, 0 }, { 0, 0, 1, 0, 0 },
				{ 0, 0, 0, 1, 0 }, { 0, 0, 0, 0, 1 } });

		// Creates vectors
		threeVec = new Vector(new double[] { 2.1, 4.7, -0.8 });
		fiveVec = new Vector(new double[] { 10, 1.5, 200, 17.2, 3.14 });
		twoVec = new Vector(new double[] { 1000, 1 });
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void matrixEquality() {
		assertTrue(squareMat.equals(new Matrix(new double[][] { { 1, 2, 3 }, { 7, 8, 9 }, { 4, 5, 6 } })));
	}

	@Test
	void matrixInequalityDifferentValues() {
		assertFalse(squareMat.equals(new Matrix(new double[][] { { 1, 2, 3 }, { 7, 5, 9 }, { 4, 5, 6 } })));
	}

	@Test
	void vectorInequalityDifferentSizes() {
		assertFalse(threeVec.equals(fiveVec));
	}

	@Test
	public void createMatrixFromBadArray() {
		double arr[][] = { { 1, 2 }, { 3 } };
		assertThrows(IllegalArgumentException.class, () -> {
			new Matrix(arr);
		});
		// NOTE: The code above is an example of a lambda expression.
	}

	@Test
	void matrixToString() {
		String resultStr = "1.7 -22.4\n2.718 55.0";
		assertEquals(resultStr, twoTwoMat.toString());
	}

	@Test
	void matrixAdd() {
		assertTrue((twoTwoMat.add(twoTwoMat))
				.equals(new Matrix(new double[][] { { 1.7 * 2, -22.4 * 2 }, { 2.718 * 2, 55 * 2 } })));
	}

	@Test
	void matrixMultiply() {
		double product[][] = { { 1.7 * 1.7 - 22.4 * 2.718, -22.4 * 1.7 - 22.4 * 55 },
				{ 2.718 * 1.7 + 55 * 2.718, -22.4 * 2.718 + 55 * 55 } };
		assertTrue((twoTwoMat.multiply(twoTwoMat)).equals(new Matrix(product)));
	}

	@Test
	void vectorDotProduct() {
		double dotProdResult = threeVec.dotProduct(threeVec);
		assertEquals(2.1 * 2.1 + 4.7 * 4.7 + (-0.8) * (-0.8), dotProdResult,
				(2.1 * 2.1 + 4.7 * 4.7 + (-0.8) * (-0.8)) * 1e-14);
	}

	@Test
	void vectorMagnitude() {
		double mag = twoVec.magnitude();
		assertEquals(Math.sqrt(1000001), mag, Math.sqrt(1000001) * 1e-14);
	}

	// Matrix tests
	@Test
	public void MatrixBadArray() {
		double arr[][] = { { 1, 2, 3 }, { 1 }, { 1, 2, 3 } };
		assertThrows(IllegalArgumentException.class, () -> {
			new Matrix(arr);
		});
	}

	@Test
	public void MatrixBadArray2() {
		double arr[][] = { {}, {}, {} };
		assertThrows(IllegalArgumentException.class, () -> {
			new Matrix(arr);
		});
	}

	@Test
	public void MatrixBadMult() {
		assertThrows(IllegalArgumentException.class, () -> {
			squareMat.multiply(twoTwoMat);
		});
	}

	@Test
	public void MatrixBadSum() {
		assertThrows(IllegalArgumentException.class, () -> {
			squareMat.add(twoTwoMat);
		});
	}

	@Test
	public void ThisIsEvil() {
		Matrix evil1 = new Matrix(new double[][] { { 1, 2, 3 } });
		Matrix evil2 = new Matrix(new double[][] { { 1 }, { 2 }, { 3 } });

		assertEquals(new Matrix(new double[][] { { 14 } }), evil1.multiply(evil2));

	}

	// Vector Tests
	@Test
	public void VectorBadArray() {
		double arr[] = {};
		assertThrows(IllegalArgumentException.class, () -> {
			new Vector(arr);
		});
	}

	@Test
	public void VectorBadProduct() {
		assertThrows(IllegalArgumentException.class, () -> {
			fiveVec.dotProduct(twoVec);
		});
	}

	@Test
	public void MixedEqual() {
		assertEquals(false, twoVec.equals(twoTwoMat));
	}

	@Test
	public void VectorToString() {
		assertEquals("1000.0\n1.0", twoVec.toString());
	}

}

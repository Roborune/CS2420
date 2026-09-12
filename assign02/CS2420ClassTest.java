package assign02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Random;

/**
 * This class contains tests for CS2420Class.
 * 
 * @author CS 2420 course staff, Josh Verhaaren and Roanan Hammnons
 * @version 2025-05-21
 */
public class CS2420ClassTest {

	private CS2420Class emptyClass, verySmallClass, smallClass, largeClass;
	private Random random;
	private CS2420Student billy;
	
	@BeforeEach
	void setUp() throws Exception {
		random = new Random(100);
		
		emptyClass = new CS2420Class();
		
		verySmallClass = new CS2420Class();
		verySmallClass.addStudent(new CS2420Student("Jane", "Doe", 1010101, new EmailAddress("hi", "gmail.com")));
		verySmallClass.addStudent(new CS2420Student("Drew", "Hall", 2323232, new EmailAddress("howdy", "gmail.com")));
		verySmallClass.addStudent(new CS2420Student("Riley", "Nguyen", 4545454, new EmailAddress("hello", "gmail.com")));

		smallClass = new CS2420Class();
		smallClass.addAll("src/assign02/a_small_2420_class.txt");
		
		// Large class initialization 
		largeClass = new CS2420Class();
		for (int i = 0; i < 24; i++) {
			largeClass.addStudent(getRandomStudent());
		}
		
		// Adding pre-set student for testing cases
		billy = new CS2420Student("Billy", "Findme", 2, new EmailAddress("billy", "billy.com"));
		billy.addScore(90, "assignment");
		billy.addScore(Math.PI, "lab");
		billy.addScore(80, "exam");
		billy.addScore(42, "quiz");
		largeClass.addStudent(billy);
		
		// 25 students after billy
		for (int i = 0; i < 25; i++) {
			largeClass.addStudent(getRandomStudent());
		}
		
	}
	
	// Empty CS 2420 class tests --------------------------------------------------------------------------

	@Test
	public void testEmptyLookupUNID() {
		assertNull(emptyClass.lookup(1234567));
	}
	
	@Test
	public void testEmptyLookupContactInfo() {
		ArrayList<CS2420Student> students = emptyClass.lookup(new EmailAddress("hello", "gmail.com"));
		assertEquals(0, students.size());
	}
	
	@Test
	public void testEmptyAddScore() {
		// ensure no exceptions thrown
		emptyClass.addScore(1234567, 100, "assignment");
	}

	@Test
	public void testEmptyClassAverage() {
		assertEquals(0, emptyClass.computeClassAverage(), 0);
	}
	
	@Test
	public void testEmptyContactList() {
		ArrayList<EmailAddress> contactList = emptyClass.getContactList();
		assertEquals(0, contactList.size());
	}

	// Very small CS 2420 class tests --------------------------------------------------------------------

	@Test
	public void testVerySmallLookupUNID() {
		UofUStudent expected = new UofUStudent("Drew", "Hall", 2323232);
		CS2420Student actual = verySmallClass.lookup(2323232);
		assertEquals(expected, actual);
	}
	
	@Test
	public void testVerySmallLookupContactInfo() {
		UofUStudent expectedStudent = new UofUStudent("Riley", "Nguyen", 4545454);
		ArrayList<CS2420Student> actualStudents = verySmallClass.lookup(new EmailAddress("hello", "gmail.com"));
		assertEquals(1, actualStudents.size());
		assertEquals(expectedStudent, actualStudents.get(0));
	}
	
	@Test
	public void testVerySmallAddDuplicateStudent() {
		boolean actual = verySmallClass.addStudent(
			new CS2420Student("Jane", "Doe", 1010101, new EmailAddress("hi", "gmail.com"))
		);
		assertFalse(actual);
	}
	
	@Test
	public void testVerySmallAddNewStudent() {
		boolean actual = verySmallClass.addStudent(
			new CS2420Student("Jane", "Doe", 1010100, new EmailAddress("hi", "gmail.com"))
		);
		assertTrue(actual);		
	}

	@Test
	public void testVerySmallStudentFinalScore0() {
		CS2420Student student = verySmallClass.lookup(2323232);
		student.addScore(86.5, "assignment");
		student.addScore(75, "exam");
		student.addScore(89.2, "quiz");
		assertEquals(0, student.computeFinalScore(), 0);
	}
	
	@Test
	public void testVerySmallStudentFinalGradeNA() {
		CS2420Student student = verySmallClass.lookup(2323232);
		student.addScore(86.5, "assignment");
		student.addScore(75, "exam");
		student.addScore(100, "lab");
		assertEquals("N/A", student.computeFinalGrade());
	}
	
	@Test
	public void testVerySmallStudentFinalScore() {
		CS2420Student student = verySmallClass.lookup(2323232);
		student.addScore(86.5, "assignment");
		student.addScore(55, "exam");
		student.addScore(90, "lab");
		student.addScore(89.2, "quiz");
		student.addScore(99, "assignment");
		student.addScore(80, "lab");
		student.addScore(77.7, "quiz");
		assertEquals(72.59625, student.computeFinalScore(), 0.001);
	}
	
	@Test
	public void testVerySmallStudentFinalGrade() {
		CS2420Student student = verySmallClass.lookup(2323232);
		student.addScore(86.5, "assignment");
		student.addScore(75, "exam");
		student.addScore(90, "lab");
		student.addScore(89.2, "quiz");
		student.addScore(99, "assignment");
		student.addScore(80, "lab");
		student.addScore(77.7, "quiz");
		assertEquals("B-", student.computeFinalGrade());
	}
	
	@Test
	public void testVerySmallStudentComputeScoreTwice() {
		CS2420Student student = verySmallClass.lookup(2323232);
		student.addScore(86.5, "assignment");
		student.addScore(75, "exam");
		student.addScore(90, "lab");
		student.addScore(89.2, "quiz");
		student.addScore(99, "assignment");
		student.addScore(80, "lab");
		student.addScore(77.7, "quiz");
		student.computeFinalScore();   
		student.addScore(70, "lab");
		student.addScore(54.5, "exam");
		assertEquals(77.09625, student.computeFinalScore(), 0.001);
	}

	@Test
	public void testVerySmallUpdateName() {
		verySmallClass.lookup(1010101).updateName("John", "Doe");
		ArrayList<CS2420Student> students = verySmallClass.lookup(
			new EmailAddress("hi", "gmail.com")
		);
		assertEquals("John", students.get(0).getFirstName());
		assertEquals("Doe", students.get(0).getLastName());
	}	
	
	// Small CS 2420 class tests -------------------------------------------------------------------------

	@Test
	public void testSmallLookupContactInfo() {
		UofUStudent expectedStudent1 = new UofUStudent("Kennedy", "Miller", 888888);
		UofUStudent expectedStudent2 = new UofUStudent("Taylor", "Miller", 999999);

		ArrayList<CS2420Student> actualStudents = smallClass.lookup(
			new EmailAddress("we_love_puppies", "geemail.com")
		);
		assertEquals(2, actualStudents.size());
		assertTrue(actualStudents.contains(expectedStudent1));
		assertTrue(actualStudents.contains(expectedStudent2));
	}
	
	@Test
	public void testSmallGetContactList() {
		ArrayList<EmailAddress> actual = smallClass.getContactList();
		assertEquals(9, actual.size());
	}
		
	@Test
	public void testSmallStudentFinalScore() {
		CS2420Student student = smallClass.lookup(333333);
		assertEquals(95.58272, student.computeFinalScore(), 0.001);
	}
		
	@Test
	public void testSmallComputeClassAverage() {
		assertEquals(77.4857, smallClass.computeClassAverage(), 0.001);
	}
	
	// Large class tests ---------------------------------------------------------------------------------
	
	@Test
	public void testLargeClassLookUpUNID() {
		assertEquals(billy,largeClass.lookup(2));
	}
	
	@Test
	public void testLargeClassLookUpEmail() {
		assertTrue(largeClass.lookup(new EmailAddress("billy", "billy.com")).contains(billy));
	}
	
	@Test
	public void testLargeClassAddStudent() {
		assertTrue(largeClass.addStudent(getRandomStudent()));
	}
	
	@Test
	public void testLargeClassAddScore() {
		assertEquals(billy.computeFinalScore(), 74.88561, 0.001);
		largeClass.addScore(2, 99, "lab");
		assertEquals(billy.computeFinalScore(), 78.48030, 0.001);
	}
	
	@Test
	public void testLargeClassContactList() {
		assertTrue(largeClass.getContactList().contains(billy.getContactInfo()));
	}

	@Test
	public void testLargeClassAddDuplicateStudent() {
		assertFalse(largeClass.addStudent(billy));
	}
	
	@Test
	public void testLargeClassFinalGrade() {
		// We can't know beforehand exactly, but the average should be around 50%
		assertEquals(largeClass.computeClassAverage(), 50.0, 4.0);
	}
	
	// Category failure tests ----------------------------------------------------------
	
	@Test
	public void testMissingScoreCategory() {
		CS2420Student bobby = new CS2420Student("Bobby", "Bobbers", 148029, new EmailAddress("bobby", "coolest.net"));
		bobby.addScore(100, "assignment");
		bobby.addScore(100, "quiz");
		bobby.addScore(90, "exam");
		
		// With score missing, should return 0
		assertEquals(bobby.computeFinalScore(), 0.0);
	}
	
	@Test
	public void testMissingFinalGrade() {
		CS2420Student belly = new CS2420Student("Bobby", "Bobbers", 148029, new EmailAddress("belly", "coolest.net"));
		belly.addScore(78, "quiz");
		belly.addScore(98, "lab");
		belly.addScore(47, "exam");
		
		// With score missing, should return "N/A"
		assertEquals(belly.computeFinalGrade(), "N/A");
	}
	
	@Test
	public void testInvalidCategory() {
		assertThrows(IllegalArgumentException.class, () -> billy.addScore(98, "Extra credit"));
	}
	
	/**
	 * Gets a CS2420 student with a random name, email, and scores (between 1 and 10 in each category).
	 * 
	 * @return randomized CS2420 student
	 */
	private CS2420Student getRandomStudent() {
		String firstName = getRandomString(random.nextInt(3,7));
		String lastName = getRandomString(random.nextInt(6,20));
		EmailAddress email = new EmailAddress(firstName,"gmail.com");
		
		CS2420Student student = new CS2420Student(firstName, lastName, random.nextInt(0, 999999), email);
		addRandomScores(student, "assignment");
		addRandomScores(student, "lab");
		addRandomScores(student, "quiz");
		addRandomScores(student, "exam");
		
		return student;
	}
	
	/**
	 * Adds between 1 and 10 random scores between 0 and 100 to a student in a given category.
	 * 
	 * @param student - student to add scores to
	 * @param category - category to add scores to
	 */
	private void addRandomScores(CS2420Student student, String category) {
		int scoreCount = random.nextInt(1,10);
		for (int i = 0; i <= scoreCount; i++) {
			student.addScore(random.nextDouble(0,100), category);
		}
	}
	
	/**
	 * Gets a random string of lower-case characters.
	 * 
	 * @param length - length of random string (in characters)
	 * @return string of random lower-case characters
	 */
	private String getRandomString(int length) {
		String string = "";
		for (int i = 0; i <= length; i++) {
			string += (char)random.nextInt(97,123); // 97-122 is lower-case char ASCII range
		}
		return string;
	}
}
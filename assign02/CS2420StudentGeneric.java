package assign02;

/**
 * Represents a CS2420 student with an email address and scores weighted by category as the syllabus specifies.
 * The type of this class should be the type of contact of the student.
 * 
 * @author Josh Verhaaren and Roanan Hammons
 * @version 2025-05-21
 */
public class CS2420StudentGeneric<Type> extends UofUStudent {
	private Type contactInfo;
	private double assignmentTotal, labTotal, quizTotal, examTotal;
	private int assignmentCount, labCount, quizCount, examCount;
	
	/**
	 * Creates a new CS2420 student.
	 * 
	 * @param firstName - student's first name
	 * @param lastName - student's last name
	 * @param uNID - student's UNID
	 * @param contactInfo - student's email
	 */
	public CS2420StudentGeneric(String firstName, String lastName, int uNID, Type contactInfo) {
		super(firstName, lastName, uNID);
		this.contactInfo = contactInfo;
	}

	/**
	 * Gets the email address of this student.
	 * 
	 * @return student's email
	 */
	public Type getContactInfo() {
		return contactInfo;
	}
	
	/**
	 * Adds a score out of 100 to the student's total grade that is weighted by category.
	 * The categories are as follows:
	 * - "assignment" = 35% of grade
	 * - "lab" = 7.5% of grade
	 * - "quiz" = 7.5% of grade
	 * - "exam" = 50% of grade
	 * 
	 * @param score - score out of 100 possible points
	 * @param category - category which the score falls into
	 * @throws IllegalArgumentException if category is not one of those listed above
	 */
	public void addScore(double score, String category) {
		switch(category) {
			case "assignment" -> {
				assignmentTotal += score;
				assignmentCount++;
			}
			case "lab" -> {
				labTotal += score;
				labCount++;
			}
			case "quiz" -> {
				quizTotal += score;
				quizCount++; 
			}
			case "exam" -> {
				examTotal += score;
				examCount++;
			}
			default -> throw new IllegalArgumentException(category + " is not a valid category.");
		}
	}
	
	/**
	 * Gets the final combined score out of a possible score of 100.
	 * Returns 0.0 if a score is not entered in each category of the grade.
	 * 
	 * @return score out of 100 points or 0.0 if all categories do not have a score
	 */
	public double computeFinalScore() {
		if (!hasEachScore()) return 0.0;
		
		// Compute weighted averages
		double weightedAssignmentAverage = assignmentTotal / assignmentCount * 0.35; // 35%
		double weightedLabAverage = labTotal / labCount * 0.075; // 7.5%
		double weightedQuizAverage = quizTotal / quizCount *0.075; // 7.5%
		double weightedExamAverage = examTotal / examCount * 0.5; // 50%
		
		// Sum of weighted averages
		return weightedAssignmentAverage + weightedLabAverage + weightedQuizAverage + weightedExamAverage;
	}
	
	/**
	 * Gets the final letter grade (as specified in the syllabus) for the student.
	 * Returns "N/A" if a score is not entered in each category of the grade.
	 * 
	 * @return the final letter grade or "N/A" if all categories do not have a score
	 */
	public String computeFinalGrade() {
		if(!hasEachScore()) return "N/A";
		
		double grade = computeFinalScore();
		if (grade >= 93) return "A";
		if (grade >= 90) return "A-";
		if (grade >= 87) return "B+";
		if (grade >= 83) return "B";
		if (grade >= 80) return "B-";
		if (grade >= 77) return "C+";
		if (grade >= 73) return "C";
		if (grade >= 70) return "C-";
		if (grade >= 67) return "D+";
		if (grade >= 63) return "D";
		if (grade >= 60) return "D-";
		return "E";
	}
	
	/**
	 * Gets whether a score has been entered in each category.
	 * 
	 * @return whether a score has been entered in each category
	 */
	private boolean hasEachScore() {
		return assignmentCount > 0 && labCount > 0 && quizCount > 0 && examCount > 0;
	}
	
}

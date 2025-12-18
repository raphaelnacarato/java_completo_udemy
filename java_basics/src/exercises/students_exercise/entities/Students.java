package exercises.students_exercise.entities;

public class Students {
	public String name;
	public double grade1;
	public double grade2;
	public double grade3;
	public String approved;
	public double missingPoints;

	public double finalGrade() {
		checkPass(grade1 + grade2 + grade3);

		return grade1 + grade2 + grade3;
	}

	public String checkPass(double notaFinal) {
		if (notaFinal >= 60) {
			return approved = "PASS";
		} else {
			missingPoints = 60 - notaFinal;
			return approved = "FAILED";
		}
	}

}

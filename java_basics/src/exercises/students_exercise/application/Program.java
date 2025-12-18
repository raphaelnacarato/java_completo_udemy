package exercises.students_exercise.application;

import exercises.students_exercise.entities.Students;

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Students students = new Students();

		System.out.println("Digite o nome do estudante e as três notas: ");
		students.name = sc.nextLine();
		students.grade1 = sc.nextDouble();
		students.grade2 = sc.nextDouble();
		students.grade3 = sc.nextDouble();

		System.out.println("FINAL GRADE =  " + String.format("%.2f", students.finalGrade()));
		System.out.println(students.approved);
		if (students.approved == "FAILED") {
			System.out.println("MISSING " + String.format("%.2f", students.missingPoints) + " POINTS");
		}

		sc.close();
	}
}

package exercises.triangle_exercise.application;

import java.util.Scanner;

public class triangle_problem_without_object {

	public static void main(String[] arg) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the measures of triangle X: ");
		double x1 = sc.nextDouble();
		double x2 = sc.nextDouble();
		double x3 = sc.nextDouble();

		double areaX;
		double areaY;
		double pX;
		double pY;

		pX = (x1 + x2 + x3) / 2;

		areaX = Math.sqrt(pX * (pX - x1) * (pX - x2) * (pX - x3));

		System.out.println("Enter the measures of triangle Y: ");
		double y1 = sc.nextDouble();
		double y2 = sc.nextDouble();
		double y3 = sc.nextDouble();

		pY = (y1 + y2 + y3) / 2;

		areaY = Math.sqrt(pY * (pY - y1) * (pY - y2) * (pY - y3));

		System.out.printf("triangle_exercise.entities.Triangle X area: %.4f%n", areaX);
		System.out.printf("triangle_exercise.entities.Triangle X area: %.4f%n", areaY);

		if (areaX > areaY) {
			System.out.println("Larger area: X");

		} else {
			System.out.println("Larger area: Y");
		}

		sc.close();
	}
}

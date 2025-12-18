package abstractMethods.exercise_1.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import abstractMethods.exercise_1.entities.Circle;
import abstractMethods.exercise_1.entities.Rectangle;
import abstractMethods.exercise_1.entities.Shape;
import abstractMethods.exercise_1.enums.Color;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		List<Shape> list = new ArrayList<>();

		System.out.print("Enter the number of shapes: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println("Shape #" + i + " data:");
			System.out.print("Rectangle or Circle (r/c)? ");
			char type = sc.next().charAt(0);
			System.out.print("Color (BLACK/BLUE/RED): ");
			Color color = Color.valueOf(sc.next());

			if (type == 'r') {
				System.out.print("Width: ");
				double width = sc.nextDouble();
				System.out.print("Height: ");
				double height = sc.nextDouble();

				list.add(new Rectangle(color, width, height));

			} else {
				System.out.print("Radius: ");
				double radius = sc.nextDouble();

				list.add(new Circle(color, radius));

			}
		}

		System.out.println();
		System.out.println("SHAPE AREA");
		for (Shape shape : list) {
			System.out.println("AREA: " + String.format("%.2f", shape.area()));
		}
		sc.close();

	}

}

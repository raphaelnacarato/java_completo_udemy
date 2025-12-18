package exercises.rectangle_exercise.entities;

public class Rectangle {
	public double width;
	public double height;

	public double area() {
		return width * height;
	}

	public double perimeter() {
		return 2 * (width + height);
	}

	public double diagonal() {
		double diagonal = Math.pow(2, width) + Math.pow(2, height);

		return Math.sqrt(diagonal);
	}
}

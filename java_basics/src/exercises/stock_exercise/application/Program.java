package exercises.stock_exercise.application;

import exercises.stock_exercise.entities.Products;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter product data: ");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Price: ");
		double price = sc.nextDouble();
		// System.out.print("Quantity in stock: ");
		// int quantity = sc.nextInt();

		Products product = new Products(name, price);

		product.setName("Computer");
		System.out.println("Updated name " + product.getName());
		product.setPrice(1200);
		System.out.println("Updated price " + product.getPrice());

		System.out.println();
		System.out.printf("Product data: " + product);

		System.out.println();
		System.out.print("Enter the number of products to be added in Stock: ");
		int quantity = sc.nextInt();
		product.addProducts(quantity);

		System.out.println();
		System.out.printf("Product data: " + product);

		System.out.println();
		System.out.print("Enter the number of products to be removed in Stock: ");
		quantity = sc.nextInt();
		product.removeProducts(quantity);

		System.out.println();
		System.out.printf("Product data: " + product);

		sc.close();
	}
}

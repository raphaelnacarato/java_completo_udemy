package composition.exercise_3.application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import composition.exercise_3.entities.Client;
import composition.exercise_3.entities.Order;
import composition.exercise_3.entities.OrderItem;
import composition.exercise_3.entities.Product;
import composition.exercise_3.entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Scanner sc = new Scanner(System.in);

		Date moment = new Date();

		System.out.println("Enter client data:");
		System.out.print("Name: ");
		String clientName = sc.next();
		sc.next();
		System.out.print("Email: ");
		String clientEmail = sc.next();
		System.out.print("Birth date (DD/MM/YYYY): ");
		Date birthDate = sdf.parse(sc.next());

		Order order = new Order(moment, OrderStatus.valueOf("PROCESSING"),
				new Client(clientName, clientEmail, birthDate));

		System.out.println("Enter order data:");
		System.out.println("Status: " + OrderStatus.valueOf("PROCESSING"));

		System.out.print("How many items to this order? ");
		int orderQuantity = sc.nextInt();

		for (int i = 1; i <= orderQuantity; i++) {
			System.out.println("Enter #" + i + " item data:");
			System.out.print("Product name: ");
			String productName = sc.next();
			System.out.print("Product price: ");
			double productPrice = sc.nextDouble();
			System.out.print("Quantity: ");
			int productQuantity = sc.nextInt();

			OrderItem orderItem = new OrderItem(productQuantity, new Product(productName, productPrice));

			order.addItem(orderItem);
		}

		System.out.println();

		System.out.println("ORDER SUMMARY:");
		System.out.println(order);

		sc.close();

	}

}

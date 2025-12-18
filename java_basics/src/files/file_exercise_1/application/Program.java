package files.file_exercise_1.application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import files.file_exercise_1.entities.Product;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		List<Product> list = new ArrayList<>();

		File path = new File("c:\\temp\\testeJava.csv");

		try (BufferedReader br = new BufferedReader(new FileReader(path))) {

			String line = br.readLine();

			while (line != null) {
				String[] vect = line.split(",");

				String productName = vect[0].trim().substring(1);
				Double productPrice = Double.parseDouble(vect[1].trim());
				Integer productQuantity = Integer.parseInt(vect[2].substring(1, 2));

				line = br.readLine();

				productName = vect[0].trim().substring(1);
				productPrice = Double.parseDouble(vect[1].trim());
				productQuantity = Integer.parseInt(vect[2].substring(1, 2));

				list.add(new Product(productName, productPrice, productQuantity));
			}

			for (Product i : list) {
				System.out.println(i);
			}

		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());

		} finally {
			sc.close();

		}

	}

}

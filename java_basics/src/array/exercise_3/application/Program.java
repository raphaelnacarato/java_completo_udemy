package array.exercise_3.application;

import java.util.Scanner;

import array.exercise_3.entities.Room;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int rooms = 10;

		Room[] vect = new Room[rooms];

		System.out.print("How many rooms will be rented? ");
		int rents = sc.nextInt();

		System.out.println();

		for (int i = 0; i < rents; i++) {
			sc.nextLine();
			System.out.println("Rent #" + (i + 1));

			System.out.print("Name: ");
			String name = sc.nextLine();

			System.out.print("Email: ");
			String email = sc.nextLine();

			System.out.print("Room: ");
			int roomSelected = sc.nextInt();

			System.out.println();

			vect[roomSelected] = new Room(name, email);
		}

		System.out.println("Busy rooms:");
		for (int i = 0; i < vect.length; i++) {
			if (vect[i] != null) {
				System.out.println(i + ": " + vect[i].getName() + ", " + vect[i].getEmail());
			}
		}

		sc.close();
	}

}

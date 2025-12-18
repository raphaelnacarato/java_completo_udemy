package abstractMethods.exercise_2.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import abstractMethods.exercise_2.entities.CompanyPeople;
import abstractMethods.exercise_2.entities.IndividualPeople;
import abstractMethods.exercise_2.entities.People;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		List<People> list = new ArrayList<>();

		System.out.print("Enter the number of tax payers: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println("Tax payer #" + i + " data:");

			System.out.print("Individual or Company (i/c)");
			char type = sc.next().charAt(0);
			sc.nextLine();
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Annual Income: ");
			double annualIncome = sc.nextDouble();

			if (type == 'i') {
				System.out.print("Health expenditures: ");
				double heathExpenses = sc.nextDouble();

				list.add(new IndividualPeople(name, annualIncome, heathExpenses));
			} else {
				System.out.print("Number of employees: ");
				int qttyEmployees = sc.nextInt();

				list.add(new CompanyPeople(name, annualIncome, qttyEmployees));
			}

		}

		System.out.println();
		System.out.println("TAXES PAID");

		for (People people : list) {
			System.out.println(people.getName() + ": $ " + String.format("%.2f", people.taxesPayment()));

		}

		double sum = 0.0;
		for (People people : list) {
			sum += people.taxesPayment();
		}

		System.out.println();
		System.out.println("TOTAL TAXES: $ " + String.format("%.2f", sum));

		sc.close();
	}

}

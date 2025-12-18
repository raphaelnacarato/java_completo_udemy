package list.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import list.entities.Employee;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		List<Employee> list = new ArrayList<>();

		System.out.print("How many employees will be registered? ");
		int employees = sc.nextInt();

		System.out.println();

		for (int i = 0; i < employees; i++) {
			sc.nextLine();
			System.out.println("Employee #" + (i + 1));

			System.out.print("Id: ");
			int id = sc.nextInt();

			sc.nextLine();

			System.out.print("Name: ");
			String name = sc.nextLine();

			System.out.print("Salary: ");
			double salary = sc.nextDouble();

			System.out.println();

			Employee employee = new Employee(id, name, salary);

			list.add(employee);
		}

		System.out.print("Enter the employee id that will have salary increase: ");
		int employeeId = sc.nextInt();

		List<Employee> result = list.stream().filter(x -> x.getId() == employeeId).collect(Collectors.toList());

		if (result.size() == 0) {
			System.out.println("This id does not exist!");

		} else {
			System.out.print("Enter the percentage: ");
			double percentage = sc.nextDouble();

			for (Employee x : result) {
				x.increaseSalary(x.getSalary(), percentage);
			}

		}

		System.out.println();
		System.out.println("List of employees:");
		for (Employee x : list) {
			System.out.println(x);
		}

		sc.close();
	}

}

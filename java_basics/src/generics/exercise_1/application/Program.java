package generics.exercise_1.application;

import java.util.Scanner;

import generics.exercise_1.service.PrintService;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		PrintService<String> ps = new PrintService<>();

		System.out.print("Hom many values? ");
		int qtty = sc.nextInt();

		for (int i = 0; i < qtty; i++) {
			String value = sc.next();

			ps.addValue(value);
		}

		ps.print();

		sc.close();
	}

}

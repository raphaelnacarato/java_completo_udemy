package exercises.currencyQuotation_exercise.application;

import exercises.currencyQuotation_exercise.util.Calculator;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("What is the dollar price: ");
		Calculator.dollarPrice = sc.nextDouble();
		System.out.print("How many dollars will be bought: ");
		Calculator.dollarQuantity = sc.nextDouble();

		System.out.print("Amount to be paid in reais = " + String.format("%.2f", Calculator.currentConverter()));

		sc.close();
	}
}

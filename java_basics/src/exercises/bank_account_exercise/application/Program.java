package exercises.bank_account_exercise.application;

import exercises.bank_account_exercise.entities.Account;

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Account account;

		System.out.print("Enter account number: ");
		int accountNumber = sc.nextInt();
		System.out.print("Enter account holder: ");
		sc.nextLine();
		String holder = sc.nextLine();
		System.out.print("Is there an initial deposit (y/n)? ");
		char hasInitialDeposit = sc.next().charAt(0);

		if (hasInitialDeposit == 'y') {
			System.out.print("Enter initial deposit value: ");
			double initialDeposit = sc.nextDouble();

			account = new Account(accountNumber, holder, initialDeposit);
		} else {
			account = new Account(accountNumber, holder);
		}

		System.out.println();
		System.out.println("Account data:");
		System.out.println(account);

		System.out.println();
		System.out.print("Enter a deposit value ");
		double deposit = sc.nextDouble();

		account.deposit(deposit);
		System.out.println("Updated account data:");
		System.out.println(account);

		System.out.println();
		System.out.print("Enter a withdraw value ");
		double withdraw = sc.nextDouble();

		account.withdraw(withdraw);
		System.out.println("Updated account data:");
		System.out.println(account);

		sc.close();
	}
}

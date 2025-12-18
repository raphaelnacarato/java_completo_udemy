package heranca.application;

import heranca.entities.Account;
import heranca.entities.BusinessAccount;
import heranca.entities.SavingsAccount;

public class Program {

	public static void main(String[] args) {

		Account acc = new Account(1001, "Alex", 0.0);
		BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.0);
		
		System.out.println(acc);

		// UPCASTING
		Account acc1 = bacc;
		Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 200.0);
		Account acc3 = new SavingsAccount(1004, "Ana", 0.0, 0.01);

		System.out.println(acc1);
		// DOWNCASTING

		BusinessAccount acc4 = (BusinessAccount) acc2;
		acc4.loan(100.0);

		// BusinessAccount acc5 = (BusinessAccount)acc3;
		// nao permitido pq o acc3 é SavingsAccount e nao BusinessAccount;

		if (acc3 instanceof BusinessAccount) {
			BusinessAccount acc5 = (BusinessAccount) acc3;
			acc5.loan(200.0);
			System.out.println("Loan!");
		}

		if (acc3 instanceof SavingsAccount) {
			SavingsAccount acc5 = (SavingsAccount) acc3;
			acc5.updateBalance();
			System.out.println("Update!");
		}

		// OVERRIDE

		Account accNotOverride = new Account(1001, "Alex", 1000.0);
		accNotOverride.withdraw(200.0);
		System.out.println("accNotOverride = " + accNotOverride.getBalance());

		Account accOverride = new SavingsAccount(1001, "Alex", 1000.0, 0.01);
		accOverride.withdraw(200.0);
		System.out.println("accOverride = " + accOverride.getBalance());

		// OVERRIDE WITH SUPER

		Account accOverrideWithSuper = new BusinessAccount(1003, "Bob", 1000.0, 500.0);
		accOverrideWithSuper.withdraw(200.0);
		System.out.println("accOverrideWithSuper = " + accOverrideWithSuper.getBalance());

		// POLIMORFISMO

		Account x = new Account(1020, "Alex", 1000.0);
		Account y = new SavingsAccount(1023, "Maria", 1000.0, 0.01);

		x.withdraw(50.0);
		y.withdraw(50.0);

		System.out.println("x = " + x.getBalance());
		System.out.println("y = " + y.getBalance());

	}

}

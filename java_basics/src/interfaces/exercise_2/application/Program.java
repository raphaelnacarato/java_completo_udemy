package interfaces.exercise_2.application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import interfaces.exercise_2.models.entities.Contract;
import interfaces.exercise_2.models.services.ContractProcessService;
import interfaces.exercise_2.models.services.PaypalPaymentService;

public class Program {

	public static void main(String[] args) throws ParseException {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		System.out.println("Enter contract data");
		System.out.print("Number: ");
		int contractNumber = sc.nextInt();
		sc.nextLine();
		System.out.print("Date (dd/MM/yyyy): ");
		Date contractDate = sdf.parse(sc.nextLine());
		System.out.print("Contract value: ");
		double contractValue = sc.nextDouble();

		System.out.print("Enter number of installments: ");
		int installment = sc.nextInt();

		Contract contract = new Contract(contractNumber, contractDate, contractValue);

		System.out.println("Installments:");
		ContractProcessService contractProcess = new ContractProcessService(new PaypalPaymentService());
		contractProcess.processPayment(contract, installment);

				

		sc.close();
	}

}

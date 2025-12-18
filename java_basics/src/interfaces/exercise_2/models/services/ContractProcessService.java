package interfaces.exercise_2.models.services;

import java.util.Date;

import interfaces.exercise_2.models.entities.Contract;

public class ContractProcessService {

	private PaymentService paymentService;

	public ContractProcessService(PaymentService paymentService) {
		this.paymentService = paymentService;
	}

	public void processPayment(Contract contract, int installment) {
		Date contractDate = contract.getDate();
		double totalValue = contract.getTotalValue();

		paymentService.payments(totalValue, installment, contractDate);

		paymentService.list();
	}
}

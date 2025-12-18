package interfaces.exercise_2.models.services;

import java.util.Date;

public interface PaymentService {

	void payments(double amount, int installment, Date dueDate);

	void list();
}

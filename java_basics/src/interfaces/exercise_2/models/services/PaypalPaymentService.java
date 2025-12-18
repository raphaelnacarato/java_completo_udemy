package interfaces.exercise_2.models.services;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import interfaces.exercise_2.models.entities.Installment;

public class PaypalPaymentService implements PaymentService {

	List<Installment> list = new ArrayList<>();
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	public void payments(double amount, int installment, Date dueDate) {

		for (int i = 1; i <= installment; i++) {
			double result = amount / installment + (amount / installment * 0.01 * i);
			double finalResult = result + (result * 0.02);

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dueDate);
			calendar.add(Calendar.MONTH, i);
			Date installmentDate = calendar.getTime();

			list.add(new Installment(installmentDate, finalResult));
		}
	}

	public void list() {
		for (Installment l : list) {
			System.out.println(sdf.format(l.getDueDate()) + " - " + l.getAmount());
		}

	}
}

package abstractMethods.exercise_2.entities;

public class IndividualPeople extends People {

	private Double healthExpenses;

	public IndividualPeople() {
		super();
	}

	public IndividualPeople(String name, Double annualIncome, Double healthExpenses) {
		super(name, annualIncome);
		this.healthExpenses = healthExpenses;
	}

	public Double getHealthExpenses() {
		return healthExpenses;
	}

	public void setHealthExpenses(Double healthExpenses) {
		this.healthExpenses = healthExpenses;
	}

	@Override
	public Double taxesPayment() {

		if (super.getAnnualIncome() < 20000 && healthExpenses > 0) {
			return super.getAnnualIncome() * 0.15 - healthExpenses * 0.5;

		} else if (super.getAnnualIncome() < 20000 && healthExpenses == 0) {
			return super.getAnnualIncome() * 0.15;

		} else if (super.getAnnualIncome() >= 20000 && healthExpenses > 0) {
			return super.getAnnualIncome() * 0.25 - healthExpenses * 0.5;

		} else {
			return super.getAnnualIncome() * 0.25;
		}

	}

}

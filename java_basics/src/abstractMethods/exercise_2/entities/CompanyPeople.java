package abstractMethods.exercise_2.entities;

public class CompanyPeople extends People {

	private Integer employeesQuantity;

	public CompanyPeople() {

	}

	public CompanyPeople(String name, Double annualIncome, Integer employeesQuantity) {
		super(name, annualIncome);
		this.employeesQuantity = employeesQuantity;
	}

	public Integer getEmployeesQuantity() {
		return employeesQuantity;
	}

	public void setEmployeesQuantity(Integer employeesQuantity) {
		this.employeesQuantity = employeesQuantity;
	}

	@Override
	public Double taxesPayment() {

		if (employeesQuantity > 10) {
			return (super.getAnnualIncome() * 0.14);

		} else {
			return (super.getAnnualIncome() * 0.16);
		}
	}

}

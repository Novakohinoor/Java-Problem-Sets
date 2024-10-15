package ProblemSet_3c;

public class Employee {
	private int id;
	private String forename;
	private String surname;
	private AnnualSalary salary;
	private Position companyPosition;
	public Employee(int id, String forename, String surname,
			AnnualSalary salary, Position companyPosition) {
		this.id = id;
		this.forename = forename;
		this.surname = surname;
		this.salary = salary;
		this.companyPosition = companyPosition;
	}
	public void displayEmployeeName() {
		System.out.println(forename + " " + surname);
	}
	private boolean eligibleForBonus() {
		if (salary.getSalary() > 40000) {
			return eligibleForBonus();
		} else {
			return false;
		}
	}
	public String toString() {
		if (eligibleForBonus()) {
		return surname + ", " + forename + " (" + id + "): "
		+ companyPosition.getRoleName() + " at £" + salary.getSalary()
		+ " (£" + salary.calculateTax()
		+ " tax) and is eligible for bonus.";
		} else {
			return surname + ", " + forename + " (" + id + "): "
		+ companyPosition.getRoleName() + " at £" + salary.getSalary()
		+ " (£" + salary.calculateTax()
		+ " tax) and is not eligible for bonus.";
		}
	}
	public int getId() {
		return id;
	}
	public String getForename() {
		return forename;
	}
	public String getSurname() {
		return surname;
	}
	public double getSalary() {
		return salary.getSalary();
	}
	public String getPositionName() {
		return companyPosition.getRoleName();
	}
}

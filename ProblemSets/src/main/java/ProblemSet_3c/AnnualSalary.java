package ProblemSet_3c;

public class AnnualSalary {
	private double salary;
	private static final double PERSONAL_ALLOWANCE = 12570;
	private static final double BASIC_RATE = 50270;
	private static final double HIGHER_RATE = 125140;
	public AnnualSalary() {
	}
	public double calculateTax() {
		if (salary >= PERSONAL_ALLOWANCE && salary <= BASIC_RATE) {
			return (salary - PERSONAL_ALLOWANCE) * 0.2;
		} else if (salary >= BASIC_RATE && salary <= HIGHER_RATE) {
			return (BASIC_RATE - PERSONAL_ALLOWANCE) 
					* 0.2 + (salary - BASIC_RATE) * 0.4;
		} else  if (salary >= HIGHER_RATE) {
			return (BASIC_RATE - PERSONAL_ALLOWANCE) * 0.2
					+ (HIGHER_RATE - BASIC_RATE) * 0.4
					+ (salary - HIGHER_RATE)
					* 0.45;
		} else {
			return salary * 0;
		}	
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
}

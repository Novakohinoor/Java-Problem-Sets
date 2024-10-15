package ProblemSet_2b;

public class Food {
	private String name;
	private double amountOfSugar;
	public Food(String Fname, double amtofsugar) {
		name = Fname;
		amountOfSugar = amtofsugar;
	}
	public double getAmountOfSugar() {
		return amountOfSugar;
	}
	public String getName() {
		return name;
	}
}

package ProblemSet_2b;

public class Food {
	String name;
	double amountOfSugar;
	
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

package ProblemSet_2b;

public class Meal {
	Food mainCourse;
	Food dessert;
	public Meal(Food mainCourse, Food dessert) {
		super();
		this.mainCourse = mainCourse;
		this.dessert = dessert;
	}
	public double calculateTotalSugarLevel() {
		return mainCourse.amountOfSugar + dessert.amountOfSugar;
	}
	public String toString() {
		return "Meal [mainCourse = " + mainCourse.getName() +
				", dessert = " + dessert.getName() + "]";
	}
}

package ProblemSet_2b;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Meal obj = new Meal(new Food("BLT Sandwitch", 4.7),new Food("Dark Chocolate", 48));
System.out.println(obj.toString());
System.out.println("Total amount of sugar: "+ obj.calculateTotalSugarLevel()+ "g");
	}

}

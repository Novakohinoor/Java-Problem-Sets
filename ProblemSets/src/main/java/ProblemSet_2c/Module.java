package ProblemSet_2c;

public class Module {
	private static final String name = "COM1027";//constant (value never changes)
	private Assessment assessment1;
	private Assessment assessment2;
	private Assessment assessment3;
	public Module(Assessment a1, Assessment a2, Assessment a3) {
		assessment1 = a1;
		assessment2 = a2;
		assessment3 = a3;
	}
	public double calculateAverage() {
		return ((assessment1.getMark() * 0.2) + (assessment2.getMark() * 0.2)
				+ (assessment3.getMark() * 0.6));
	}
	public String toString() {
		return name + " (" + calculateAverage() + "%)";
	}
}

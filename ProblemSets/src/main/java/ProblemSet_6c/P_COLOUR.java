package ProblemSet_6c;

public enum P_COLOUR {
RED(0),
YELLOW(1),
BLUE(2);
	private int num;
	private P_COLOUR(int num) {
		this.num = num;
	}
	public int getNum() {
		return num;
	}
}


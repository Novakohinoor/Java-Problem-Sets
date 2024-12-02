package ProblemSet_9a;

public enum VATRate {
ZERO(0.0),
LOW(0.05),
STANDARD(0.2);
	private double rate;
	private VATRate(double rate) {
		this.rate = rate;
	}
	public double getRateNum() {
		return rate;
	}
}

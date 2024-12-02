package ProblemSet_9b;

public class Charge {
private Service service;
private double Charge;
public Charge(Service service, double charge) {
	if(charge > 0) {
	this.service = service;
	this.Charge = charge;
	}else {
		throw new IllegalArgumentException();
	}
}
public double calculateVAT() {
	return Charge * (service.getRate().getRateNum());
}
public Service getService() {
	return service;
}
public double getCharge() {
	return Charge;
}
}
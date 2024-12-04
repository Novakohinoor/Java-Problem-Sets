package ProblemSet_9a;

public class Charge {
private Service service;
private double charge;
public Charge(Service service, double charge) {
	if (charge > 0) {
	this.service = service;
	this.charge = charge;
	} else {
		throw new IllegalArgumentException();
	}
}
public double calculateVAT() { /*calculation the VAT based
on the type of service chosen*/
	return charge * (service.getRate().getRateNum());
}
public Service getService() {
	return service;
}
public double getCharge() {
	return charge;
}
}

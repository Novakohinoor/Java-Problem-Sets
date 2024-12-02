package ProblemSet_9c;
import java.util.List;
import java.util.ArrayList;

public class Guest implements IGuest {
private String forename;
private String surname;
private String address;
private String telephone;
private List<Charge> charges;
public Guest(String f, String s, String a, String t) {
	this.forename = f;
	this.surname = s;
	this.address = a;
	this.telephone = t;
	charges = new ArrayList<Charge>();
}
public void addCharge(Service s, double c) {
	charges.add(new Charge(s, c));
}
public double calculateTotalChargeWithoutVAT() {
	double total = 0;
	for (Charge i : charges) {
		total += i.getCharge();
	}
	return total;
}
public double calculateVATChargeAtRate(VATRate r) {
	double totalvat = 0;
	for (Charge i : charges) {
		if (i.getService().getRate() == r) {
		totalvat += i.calculateVAT();
		}
	}
	return totalvat;
}
public double calculateTotalChargeIncVat() {
	double totalrate = 0;
	for (Charge i : charges) {
		totalrate += i.calculateVAT();
	}
	return calculateTotalChargeWithoutVAT() + totalrate;
}
public String toString() {
	return forename + " " + surname + ", " + address + ", " + telephone;
}
public List<Charge> getCharges() {
	return charges;
}
public String getForename() {
	return forename;
}
public String getSurname() {
	return surname;
}
public String getAddress() {
	return address;
}
public String getTelephone() {
	return telephone;
}
}

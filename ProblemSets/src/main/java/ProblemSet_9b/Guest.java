package ProblemSet_9b;
import java.util.List;
import java.util.ArrayList;

public class Guest implements IGuest {
private String forename; //Guest forename
private String surname; //Guest surname
private String address; //Guest's address
private String telephone; //Guest Phone number
private List<Charge> charges; /*a list of Charges to
store different charges*/
public Guest(String f, String s, String a, String t) {
	this.forename = f;
	this.surname = s;
	this.address = a;
	this.telephone = t;
	charges = new ArrayList<Charge>();
}
/*This method adds a new charge object in charges
 * list based on the parameters which create a new object*/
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

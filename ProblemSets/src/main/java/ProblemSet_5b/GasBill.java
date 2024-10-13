package ProblemSet_5b;

public class GasBill {
private String accountNumber;
private double amount;
private Customer customer;
public GasBill(String accountNumber, double amount, Customer customer) {
	this.accountNumber = accountNumber;
	this.amount = amount;
	this.customer = customer;
}
public boolean checkAccountAccuracy(String accountNumber) {
	if(accountNumber.charAt(0) == 'G' && accountNumber.charAt(5) == '-'
			&& accountNumber.charAt(10) == '-') {
		return true;
	}
	else {
		return false;
	}
}
public String displayAccountDetails() {
	if (checkAccountAccuracy(accountNumber)) {
		return "Gas Bill\n" + " Account Number:" + getAccountNumber() + "\n"
				+ " Customer:" + getCustomer() + "\n" + displayAmountDue();
	}
	else {
		return  "Gas Bill\n" + " Account Number:Invalid Account\n"
				+ " Customer:" + getCustomer() + "\n" + displayAmountDue();
	}
}
public String displayAmountDue() {
	return " Amount due:£" + amount + "0";
}
public String getAccountNumber() {
	return accountNumber;
}
public String getCustomer() {
	return customer.getName() + ". " + customer.getSurname();
}
}

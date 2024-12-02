package ProblemSet_8a;

public class Customer {
private String name = null;
private String surname = null;
private static final String NAME_CHECK = "[A-Z][a-z]*";
private static final String SURNAME_CHECK = "[A-Z][a-z]*";
public Customer(String name, String surname) {
	if (name.matches(NAME_CHECK) && surname.matches(SURNAME_CHECK)) {
		this.name = name;
		this.surname = surname;
	} else {
		throw new IllegalArgumentException();
	}
}
public char getName() {
	return name.charAt(0);
}
public boolean validateInfo(String info) {
	if (info.matches(NAME_CHECK) || info.matches(SURNAME_CHECK)) {
		return true;
	}
	return false;
}
public String toString() {
	return String.valueOf(getName()) + ". " + getSurname();
}
public String getSurname() {
	return surname;
}
public void setSurname(String surname) {
	this.surname = surname;
}
}

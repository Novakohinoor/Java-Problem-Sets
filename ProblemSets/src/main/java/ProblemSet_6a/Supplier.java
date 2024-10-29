package ProblemSet_6a;

public class Supplier {
private String name;
private String phone;
private static final String PHONE_PATTERN = "01483-[0-9]{6}";
public Supplier(String name, String phone)throws IllegalArgumentException{
	if (!phone.matches(PHONE_PATTERN)) {
		throw new IllegalArgumentException();
	}
		this.name = name;
		this.phone = phone;
}
public String toString() {
	return name + phone;
}
public String getName() {
return name;
}
public String getPhone() {
	return phone;
}
}

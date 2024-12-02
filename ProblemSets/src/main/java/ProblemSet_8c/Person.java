package ProblemSet_8c;

public class Person {
private String forname;
private String surname;
private int age;
public Person(String forname, String surname, int age) {
	this.forname = forname;
	this.surname = surname;
	this.age = age;
}
public String toString() {
	return forname + " " + surname + " (" + age + ")";
}
public String getForename() {
	return forname;
}
public String getSurname() {
	return surname;
}
public int getAge() {
	return age;
}
}

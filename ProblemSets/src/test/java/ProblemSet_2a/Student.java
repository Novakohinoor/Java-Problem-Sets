package ProblemSet_2a;

public class Student {
	
	String forename;
	String surname;
	int age;
	
	public Student (String forename, String surname, int age) {
		super();
		this.forename = forename;
		this.surname = surname;
		this.age = age;
	}
	
	public int getAge() {
		return age;
	}
	public String getFullname() {
		String Name = forename +" "+surname;
		return Name;
		
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setForename(String forename) {
		this.forename = forename;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	

}

package ProblemSet_4b;

public class Classroom {
private String room;
private static final int CAPACITY = 20;
private Student[] maxStudents;
private int Indexname;

public Classroom(String room) {
	this.room = room;
	this.maxStudents = new Student[10];
}
public void addStudents(int index, char initial, String surname) {
	maxStudents[index] = new Student(initial, surname);
	Indexname = index;
}
public String getSummary() {
	if(maxStudents[Indexname] != null) {
		String output = "";
		for(int i = 0; i < Indexname + 1; i++) {
		output += maxStudents[i].getStudentDetails();
		}
		return output;
	}
	else {
		return "No students added";
	}
}
public int howManyStudents() {
	return Indexname + 1;
}
public String getRoom() {
	return room;
}
public int getCapacity() {
	return CAPACITY;
	
}
}

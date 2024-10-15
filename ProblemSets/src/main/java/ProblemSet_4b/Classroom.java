package ProblemSet_4b;

public class Classroom {
private String room;
private static final int CAPACITY = 20;
private Student[] maxStudents;
private int indexname;

public Classroom(String room) {
	this.room = room;
	this.maxStudents = new Student[10];
}
public void addStudents(int index, char initial, String surname) {
	maxStudents[index] = new Student(initial, surname);
	indexname = index;
}
public String getSummary() {
	if (maxStudents[indexname] != null) {
		String output = "";
		for (int i = 0; i < indexname + 1; i++) {
		output += maxStudents[i].getStudentDetails();
		}
		return output;
	} else {
		return "No students added";
	}
}
public int howManyStudents() {
	return indexname + 1;
}
public String getRoom() {
	return room;
}
public int getCapacity() {
	return CAPACITY;
}
}

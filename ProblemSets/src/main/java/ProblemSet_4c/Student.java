   package ProblemSet_4c;

public class Student {
private char initial;
private String surname;
private Module[] modules;
private int indexname;
public Student(char initial, String surname) {
    this.initial = initial;
    this.surname = surname;
    modules = new Module[20];
}
public String getStudentDetails() {
return initial + ". " + surname + " " + calculateYearAverage() + "%";
}
public int calculateYearAverage() {
	int output = 0;
	for (int i = 0; i < indexname + 1; i++) {
		output += modules[i].getAverage();
	}
	return output / (indexname + 1);
}
public String displayArray() {
	String output = "";
	for (int i = 0; i < indexname + 1; i++) {
		output += modules[i].toString() + "\n";
	}
	return output + "Year Average: " + calculateYearAverage() + "%";
}
public Module getModules(int index) {
	return modules[index];
}
public void setModules(int index, String code, double average) {
	modules[index] = new Module(code, average);
	indexname = index;
}
}


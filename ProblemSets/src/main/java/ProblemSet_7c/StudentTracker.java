package ProblemSet_7c;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentTracker {
	private List<Student> studentList;
	private HashMap<Integer, Student> moduleList;
public StudentTracker() {
	studentList = new ArrayList<Student>();
	moduleList = new HashMap<Integer, Student>();
}
public void addStudent(Student s, List<Module> m) {
	studentList.add(s);
	s.addmoduleList(m);
	initialiseMap();
}
private void initialiseMap() {
	for (Student i : studentList) {
		moduleList.put(i.getUrn(), i);
	}
}
public String printStudents() {
	StringBuilder students = new StringBuilder();
	for (Student i : studentList) {
		students.append(i.getName()
		+ "(" + Integer.toString(i.getUrn()) + ")\n");
	}
	return students.toString();
}
public String printModules(int urn) {
	StringBuilder modules = new StringBuilder();
	modules.append(moduleList.get(urn).printModules());
	return "URN " + urn + " is enrolled in:\n"
	+ modules.toString();
}
}

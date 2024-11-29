package ProblemSet_8c;
import java.util.List;
import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class PersonTracker {
private List<Person> peopleList;
public PersonTracker() {
	peopleList = new ArrayList<Person>();
}
public String readTextFile(String file) {
	StringBuilder filecontent = new StringBuilder();
	try {
		String line = "";
		File fileob = new File(file);
		Scanner reader = new Scanner(fileob);
			while(reader.hasNextLine()) {
				line = reader.nextLine();
			filecontent.append(line + "\n");
			breakLine(line);
		}
		reader.close();
		
	}catch(FileNotFoundException e) {
		return "mango mango (those who know)";
	}
	return filecontent.toString();

//	String output = "";
//	try {
//		FileReader fileob = new FileReader(file);
//		BufferedReader reader = new BufferedReader(fileob);
//		String line = reader.readLine();
//		while(line != null) {
//			output += line + "\n";
//			breakLine(line);
//			line = reader.readLine();
//		}
//		reader.close();
//	}catch(IOException e) {
//		return "mango mango (those who know)";
//	}
//	return output;

}
public void addPerson(String n, String s, int a) {
	peopleList.add(new Person(n, s, a));
}
public String displayList() {
	StringBuilder list = new StringBuilder();
	for(Person i : peopleList) {
		list.append(i.toString() + "\n");
	}
	return list.toString();
}
private void breakLine(String line) {
	String regex = "[\\s]";
	String [] array = line.split(regex);
	String f = array[0];
	String s = array[1];
	int a = Integer.parseInt(array[2]);
	peopleList.add(new Person(f, s, a));
}
public String getPeopleList() {
	
	StringBuilder list = new StringBuilder();
	list.append("[");
	for(Person i : peopleList) {
		list.append(i.toString());
	}
	list.append("]");
	return list.toString();
}
}

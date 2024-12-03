package ProblemSet_8b;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Counting {
public Counting() {
}
private int i = 1;
public String readTextFile(String file) {
	StringBuilder fileread = new StringBuilder();
	File fileob = new File(file);
		try {
	Scanner readfile = new Scanner(fileob);
	while (readfile.hasNextLine()) {
		fileread.append(displayLine(readfile.nextLine(), i));
		i++;
	}
	readfile.close();
	return fileread.toString();
	} catch (FileNotFoundException e) {
			return "file not found";
	}
}
public String displayLine(String line, int counter) {
	return line + " : " + counter + "\n";
}
}

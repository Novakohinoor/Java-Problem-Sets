package ProblemSet_8b;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.IOException;

public class Counting {
public Counting() {
	
}
public String readTextFile(String file) {
	int i = 1;
	StringBuilder fileread = new StringBuilder();
	File fileob = new File(file);
		try {
	Scanner readfile = new Scanner(fileob);
	while(readfile.hasNextLine()) {
		fileread.append(readfile.nextLine() + " : " + i + "\n");
		i++;
	}
	readfile.close();
	return fileread.toString();
	}
		catch(FileNotFoundException e) {	
			return "file not found";
	}
}
public String displayLine(String line, int counter) {
	return line;
}
}

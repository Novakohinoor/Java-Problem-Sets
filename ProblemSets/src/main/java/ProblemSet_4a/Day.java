package ProblemSet_4a;

public class Day {
private String name;
private Session[] sessions;
private Session me;
private int indexname;
public Day(String name) {
	this.name = name;
	this.sessions = new Session[4];
}
public void setName(String name) {
	this.name = name;
}
public void setSessions(Session[] sessions) {
	this.sessions = sessions;
	
}
public String toString()
{
	String output = "";
	for(int i = 0; i < indexname + 1; i = i + 1) {
	output += sessions[i].getSessionName() + ": " + sessions[i].getStartTime() + " - " + sessions[i].getEndTime() + "\n";
	}
	return output;
	
}
public void display() {
	System.out.println(toString());
}
public void setSession(int index, String moduleName, int startTime, int endTime) {
	
	sessions[index] = new Session(moduleName, startTime, endTime); //this all is the session(the data type that this array could only accept) info
	indexname = index;
}
public String getName() {
	return name;
}
public Session getSessions(int num) {
	return sessions[num];
}
}

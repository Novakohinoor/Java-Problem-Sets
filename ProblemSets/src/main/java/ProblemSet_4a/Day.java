package ProblemSet_4a;

public class Day {
private String name;
private Session[] sessions;
private Session me;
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
public String ToString()
{
	return me.getSessionName() + ": " + me.getStartTime()+ " - " + me.getEndTime();
}
public void display() {
	System.out.println(ToString());
}
public void setSession(int index, String moduleName, int startTime, int endTime) {
	
	sessions[index] = new Session(moduleName, startTime, endTime);	
}
public String getName() {
	return name;
}
public Session getSessions(int num) {
	return sessions[num];
}
}

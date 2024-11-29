package ProblemSet_7a;

public class Module {
private String name;
private static final String NAME_CHECK = "COM" +
"[0-9]{4}";
public Module(String name) {
	this.name = name;
}
public String getName() {
	if (name.matches(NAME_CHECK)) {
	return name;
} else {
		return "Error";
	}
}
}

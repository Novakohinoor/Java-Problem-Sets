package ProblemSet_7b;
import java.util.ArrayList;
public class Student {
	private String name;
	private String urn;
	private static final String 
	CHECK_URN = "[0-9]{5}";
	private ArrayList<Module> modulename;
	public Student(String name, String urn) {
		this.name = name;
		this.urn = urn;
		this.modulename = new ArrayList<Module>();
	}
	public String printModules() {
		String output = "";
		
		for (int i = 0; i < modulename.size(); i++) {
			if (!modulename.isEmpty()) {
				output += modulename.get(i).getName();
			}
			if (i < modulename.size() - 1) {
				output += ", ";
			}
		}
	return output;
	}
	public void addModuleList(Module m) {
		if (m != null) {
	 modulename.add(m);
		}
	}
	public int getUrn() {
		if (urn.matches(CHECK_URN)) {
		return Integer.parseInt(urn);
		} else {
			return 0;
		}
	}
	public String getName() {
		return name;
	}
	
}

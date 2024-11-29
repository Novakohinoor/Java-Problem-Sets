package ProblemSet_7c;
import java.util.ArrayList;
import java.util.List;

public class Student {
	private String name;
	private String urn;
	private static final String 
	CHECK_URN = "[0-9]{5}";
	private List<Module> modulename;
	public Student(String name, String urn) {
		this.name = name;
		this.urn = urn;
		this.modulename = new ArrayList<Module>();
	}
	public String printModules() {
		StringBuilder module = new StringBuilder();
		
		for (Module m : modulename) {
			if (!modulename.isEmpty()) {
				module.append(m.getName());
			}
			   module.append(", ");	
			}
   module.setLength(module.length() - 2);	
	return module.toString();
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
	public void addmoduleList(List<Module> m){
		modulename = new ArrayList<>(m);
	}
	
}

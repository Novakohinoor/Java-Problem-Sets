package ProblemSet_9a;

public class Service {
private String code;
private String name;
private VATRate rate;
private static final String CODE_CHECK = "[A-Z]{4}[0-9]{5}";
public Service(String code, String name, VATRate rate) {
	if (code.matches(CODE_CHECK) && 
			(code != null && name != null)) {
	this.code = code;
	this.name = name;
	this.rate = rate;
	} else if (code == null || name == null){
		throw new NullPointerException();
	}else {
		throw new IllegalArgumentException();
	}
	
}
public String getCode() {
	return code;
}
public String getName() {
	return name;
}
public VATRate getRate() {
	return rate;
}
}

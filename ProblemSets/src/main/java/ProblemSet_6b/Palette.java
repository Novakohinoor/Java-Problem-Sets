package ProblemSet_6b;


public class Palette {
private P_COLOUR[] primaryColours;
public Palette() {
	primaryColours = new P_COLOUR[3];
}
public Palette(P_COLOUR[] p) {
	primaryColours = p;
}
public void addColour(P_COLOUR colour) {
	primaryColours[colour.getNum()] = colour;
}
public String getColours() {
	boolean empty = true;
	for (int i = 0; i < primaryColours.length; i++) {
		  if (primaryColours[i] != null) {
		    empty = false;
		    break;
		  }
		}
	String output = "";
	if (!empty) {
	for (int i = 0; i < primaryColours.length; i++) {
		if (primaryColours[i] != null) {
		output += primaryColours[i];
		if (primaryColours[i + 1] != null) {
			output += ", ";
		}
	}
	}
	} else {
		output += "No colours added";
	}
	return output;
} 
}

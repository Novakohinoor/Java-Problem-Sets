package ProblemSet_6c;
import java.util.Arrays;
import java.util.HashMap;


public class Palette {
private P_COLOUR[] primaryColours;
private HashMap<String, P_COLOUR[]> mixedcolour 
= new HashMap<String, P_COLOUR[]>();
public Palette() {
	primaryColours = new P_COLOUR[3];
}
public Palette(P_COLOUR[] p) {
	if (p.length < 4) {
	primaryColours = p;
	} else {
		throw new IllegalArgumentException();
	}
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
	StringBuilder str = new StringBuilder();
	if(!empty) {
	for (int i = 0; i < primaryColours.length; i++) {
		if (primaryColours[i] != null) {
		str.append(primaryColours[i]);
		if (primaryColours[i + 1] != null) {
			str.append(", ");
		}
	}
	}
	} else {
		str.append("No colours added");
	}
	return str.toString();
}
public String display() {
	return getColours() + " = " + mixColours();
}
public String mixColours() {
   StringBuilder str = new StringBuilder("");
   mixedcolour.put("GREEN", new P_COLOUR[]
		   {P_COLOUR.BLUE, P_COLOUR.YELLOW, null});
   mixedcolour.put("PURPLE", new P_COLOUR[] 
		   {P_COLOUR.RED, P_COLOUR.BLUE, null});
   mixedcolour.put("ORANGE", new P_COLOUR[]
		   {P_COLOUR.RED, P_COLOUR.YELLOW, null});
   mixedcolour.put("BLACK", new P_COLOUR[]
		   {P_COLOUR.YELLOW, P_COLOUR.RED, P_COLOUR.BLUE});
   if (Arrays.equals(primaryColours, mixedcolour.get("GREEN"))) {
	   str.append("GREEN");
   }
   if (Arrays.equals(primaryColours, mixedcolour.get("PURPLE"))) {
	   str.append("PURPLE");
   }
   if (Arrays.equals(primaryColours, mixedcolour.get("ORANGE"))) {
	   str.append("ORANGE");
   }
   if (Arrays.equals(primaryColours, mixedcolour.get("BLACK"))) {
	   str.append("BLACK");
   }
   return str.toString();
}
}

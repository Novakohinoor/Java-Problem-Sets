package ProblemSet_5c;

public class Pizza {
private String[] toppings;
public Pizza() {
	toppings = new String[10];
}
public void addToppings(String[] toppings) {
	this.toppings = toppings;
}
public String printToppings() {
String output = "";
for (int i = 0; i < toppings.length; i++) {
	output += toppings[i];
	if (i < toppings.length - 1) {
	output += ",";
	}
}
return output;
}
public double calculateCost() {
int occupied = 0;
for (int i = 0; i < toppings.length; i++) {
	if (toppings[i] != null) {
		occupied++;
	}
}
if (occupied == 0) {
    return 0;
} else if (occupied == 1) {
    return 9.99;
} else if (occupied >= 2 && occupied <= 3) {
    return 10.99;
} else if (occupied >= 4 && occupied <= 5) {
    return 11.99;
} else if (occupied == 6) {
    return 12.99;
} else if (occupied == 7) {
    return 13.99;
} else if (occupied == 8) {
    return 14.99;
} else if (occupied == 9) {
    return 15.99;
} else if (occupied == 10) {
    return 14.99;
} else {
    return 0;
}
}
}


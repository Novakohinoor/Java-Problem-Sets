package ProblemSet_9c;
import java.util.List;
import java.util.ArrayList;

public class Hotel {
private String name;
private List<IGuest> guests;
public Hotel(String name) {
	guests = new ArrayList<IGuest>();
	this.name = name;
}
public void addGuest(IGuest guests) {
	this.guests.add(guests);
}
public String getName() {
	return name;
}
public List<IGuest> getGuests() {
	return guests;
}
public String printGuestList() {
	StringBuilder guestdetails = new StringBuilder();
	for (IGuest i : guests) {
		guestdetails.append(i.toString() + "\n");
	}
	return name + " Hotel\n" + "Guest List\n"
+ guestdetails;
}
}

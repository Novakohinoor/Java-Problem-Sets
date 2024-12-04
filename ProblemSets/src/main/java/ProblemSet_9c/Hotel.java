package ProblemSet_9c;
import java.util.List;
import java.util.ArrayList;

public class Hotel {
private String name; //name of the hotel
private List<IGuest> guests; /*List of Guests
booking the hotel*/
public Hotel(String name) { //hotel constructor
	guests = new ArrayList<IGuest>();
	this.name = name;
}
public void addGuest(IGuest guests) { /* adding Iguest
type to guest list*/
	this.guests.add(guests);
}
public String getName() {
	return name;
}
public List<IGuest> getGuests() {
	return guests;
}
public String printGuestList() { /*printing out guest details
 from the list and accessing tostring method*/
	StringBuilder guestdetails = new StringBuilder();
	for (IGuest i : guests) {
		guestdetails.append(i.toString() + "\n");
	}
	return name + " Hotel\n" + "Guest List\n"
+ guestdetails;
}
}

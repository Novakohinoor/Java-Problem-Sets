package ProblemSet_5c;
import java.util.List;
import java.util.ArrayList;

public class Order {
private List<Pizza> pizzas;
private Customer customer;
public Order(Customer customer) {
	pizzas = new ArrayList<Pizza>();
	this.customer = customer;
}
public void addPizza(Pizza pizza) {
	pizzas.add(pizza);
}
public double calculateTotal() {
	double cost = 0;
	for (Pizza i : pizzas) { //foreach loop
	cost +=	i.calculateCost();
	}
	return cost;
}
public String printReceipt() { //"Customer: M. Zaid\n" + "Number of Pizzas: 4\n" + "Total Cost: 47.96"
	return "Customer: " + customer.toString() + "\n" +  "Number of Pizzas: " + howManyPizzasInOrder() + "\n"
			+ "Total Cost: " + calculateTotal();
}
public int howManyPizzasInOrder() {
	int output = 0;
	for (int i = 0; i < pizzas.size(); i++ ) {
		if (pizzas.get(i) != null) {
		output++;
		}
	}
	return output;
}
public String output() {
	String output = "";
	for (Pizza i : pizzas) {
		output += i.printToppings();
	}
	return output;
}
}

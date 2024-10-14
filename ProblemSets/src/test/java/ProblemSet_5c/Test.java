package ProblemSet_5c;

public class Test {

	public static void main(String[] args) {
		Customer customer = new Customer("Joe", "Bloggs");
	    Order order = new Order(customer);
		Pizza pizza = new Pizza();
		String[] toppings = new String[] { "mozzarella", "basil", "tomato" };
		pizza.addToppings(toppings);
		order.addPizza(pizza);
		Pizza pizza2 = new Pizza();
		String[] toppings2 = new String[] { "chicken", "peppers", "tomato", "corn", "bacon", "chilli" };
		pizza2.addToppings(toppings2);
		order.addPizza(pizza2);
		order.addPizza(pizza2);
		System.out.println(order.output());
	}

}

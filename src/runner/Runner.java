package runner;

import model.Cheese;

public class Runner {
	public static void main(String[] args) {
		Cheese cheese = new Cheese("pera", 15.000, 8.0); 
		Cheese cheese1 = new Cheese("crema", 1.2000, 16.0);
		System.out.println(cheese);
		System.out.println(cheese1);
	}
}

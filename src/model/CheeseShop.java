package model;

public class CheeseShop {
	private static final int MAX_CHEESES = 10;
	private Cheese[] cheeses = new Cheese[MAX_CHEESES];
	private int count = 0;

	public CheeseShop() {
		createCheeses();
	}

	private void createCheeses() {
		cheeses[count] = new Cheese("pera", 15000, 8);
		count++;
		cheeses[count] = new Cheese("crema", 12000, 12);
		count++;
		cheeses[count] = new Cheese("campesino", 12000, 15);
		count++;
	}

	public Cheese findCheese(String name) {
		Cheese cheese = null;
		for (int i = 0; i < count && cheese == null; i++) {
			if (cheeses[i].getName().equals(name)) {
				cheese = cheeses[i];
			}
		}
		return cheese;
	}

	public Cheese getCheese(int index) {
		return cheeses[index];
	}

	public int getCount() {
		return count;
	}

	public void addCheese(String name, double priceKilo, double kilo) {
		if (hasSpace()) {
			cheeses[count] = new Cheese(name, priceKilo, kilo);
			count++;
		}
	}

	public boolean hasSpace() {
		boolean space = false;
		if (count != cheeses.length) {
			space = true;
		}
		return space;
	}

	public boolean sellCheese(String name, double kilo) {
		Cheese cheese = findCheese(name);
		boolean sell = false;
		if (cheese != null && cheese.getStock() >= kilo) {
			cheese.sell(kilo);
			sell = true;
		}
		return sell;
	}

	public Cheese getMostExpensive() {
		Cheese expensive = cheeses[0];
		for (int i = 1; i < count; i++) {
			if (expensive.getPrice() < cheeses[i].getPrice()) {
				expensive = cheeses[i];
			}
		}
		return expensive;
	}

	public double getTotalValue() {
		double total = 0;
		for (int i = 0; i < count; i++) {
			total += cheeses[i].getPrice() * cheeses[i].getStock();
		}
		return total;
	}

	public boolean deleteCheese(String name) {
		int pos = -1;
		boolean delete = false;
		for (int i = 0; i < count && pos == -1; i++) {
			if (cheeses[i].getName().equals(name)) {
				pos = i;
			}
		}
		if (pos != -1) {
			for (int j = pos; j < count - 1; j++) {
				cheeses[j] = cheeses[j + 1];
			}
			count--;
			cheeses[count] = null;
			delete = true;
		}
		return delete;
	}

}

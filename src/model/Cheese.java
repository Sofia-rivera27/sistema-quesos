package model;

public class Cheese {
	private String name;
	private double pricePerKilo;
	private double stockKilo;

	public Cheese(String name, double price, double stock) {
		this.name = name;
		this.pricePerKilo = price;
		this.stockKilo = stock;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return pricePerKilo;
	}

	public double getStock() {
		return stockKilo;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(double price) {
		this.pricePerKilo = price;
	}

	public void setStock(double stock) {
		this.stockKilo = stock;
	}

	public void sell(double kilos) {
		setStock(getStock() - kilos);
	}
	
	public double calculatePrice(double kilo) {
		return getPrice() * kilo;
	}
	
	@Override
	public String toString() {
		return "Queso(Nombre: " + name + ", precio: " + pricePerKilo + ", stock: " + stockKilo + ")";
	}
	

}

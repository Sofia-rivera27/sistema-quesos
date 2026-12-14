package model;

public class Cheese {
	private String name;
	private Double pricePerKilo;
	private Double stockKilo;

	public Cheese(String name, Double price, Double stock) {
		this.name = name;
		this.pricePerKilo = price;
		this.stockKilo = stock;
	}

	public String getName() {
		return name;
	}

	public Double getPrice() {
		return pricePerKilo;
	}

	public Double getStock() {
		return stockKilo;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(Double price) {
		this.pricePerKilo = price;
	}

	public void setStock(Double stock) {
		this.stockKilo = stock;
	}

	@Override
	public String toString() {
		return "Queso(Nombre: " + name + ", precio: " + pricePerKilo + ", stock: " + stockKilo + ")";
	}

}

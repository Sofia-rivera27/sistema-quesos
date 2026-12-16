package view;

import java.util.Scanner;

import model.Cheese;
import model.CheeseShop;

public class ConsoleView {
	private CheeseShop shop;
	private Scanner sc;

	public ConsoleView() {
		shop = new CheeseShop();
		sc = new Scanner(System.in);
	}

	public void menu() {
		System.out.println("1. Listar" + "\n" + "2. Agregar queso" + "\n" + "3. Vender queso" + "\n" + "4. Buscar"
				+ "\n" + "5. Estadísticas" + "\n" + "6. Eliminar queso" + "\n" + "0. Salir");
	}

	public void run() {
		int option = 0;
		String name;
		double priceKilo;
		double kilo;
		Cheese cheese;
		do {
			menu();
			option = sc.nextInt();
			switch (option) {
			case 1:
				if (shop.getCount() == 0) {
					System.out.println("No hay quesos");
				}
				for (int i = 0; i < shop.getCount(); i++) {
					System.out.println(shop.getCheese(i));
				}
				break;
			case 2:
				if (!shop.hasSpace()) {
					System.out.println("No se pueden agregar más quesos");
				} else {
					System.out.println("Nombre del queso: ");
					name = sc.next();
					System.out.println("Precio por kilo: ");
					priceKilo = sc.nextDouble();
					System.out.println("Kilos: ");
					kilo = sc.nextDouble();
					shop.addCheese(name, priceKilo, kilo);
					System.out.println("El queso ha sido agregado con éxito");
				}
				break;
			case 3:
				System.out.println("Nombre del queso: ");
				name = sc.next();
				System.out.println("Kilos: ");
				kilo = sc.nextDouble();
				cheese = shop.findCheese(name);
				if (cheese == null) {
					System.out.println("No existe el queso " + name);
				} else if (!shop.sellCheese(name, kilo)) {
					System.out.println("No hay suficientes kilos.");
				} else {
					System.out.println("El total es de: " + cheese.calculatePrice(kilo));
				}
				break;
			case 4:
				System.out.println("Nombre del queso: ");
				name = sc.next();
				cheese = shop.findCheese(name);
				if (cheese != null) {
					System.out.println(cheese);
				} else {
					System.out.println("No existe el queso " + name);
				}

				break;
			case 5:
				cheese = shop.getMostExpensive();
				if (cheese == null) {
					System.out.println("No hay quesos");
				} else {
					System.out.println("Valor total del inventario: " + shop.getTotalValue());
					System.out.println("Queso más caro: " + cheese.getName());
				}
				break;
			case 6:
				System.out.println("Nombre del queso: ");
				name = sc.next();
				if (shop.deleteCheese(name)) {
					System.out.println("El queso" + name + "ha sido eliminado con éxito.");
				} else {
					System.out.println("El queso " + name + " no existe");
				}
				break;
			case 0:
				System.out.println("Chaitoo");
				break;
			default:
				System.out.println("Opción inválida");
			}
		} while (option != 0);
		sc.close();
	}

}

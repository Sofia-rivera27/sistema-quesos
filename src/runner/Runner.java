package runner;

import java.util.Scanner;

import model.Cheese;

public class Runner {

	public static void main(String[] args) {
		Cheese[] cheeses = new Cheese[10];
		Scanner sc = new Scanner(System.in);
		int count = 0;
		String name;
		double priceKilo;
		double kilo;
		cheeses[count] = new Cheese("pera", 15000, 8);
		count++;
		cheeses[count] = new Cheese("crema", 12000, 12);
		count++;
		cheeses[count] = new Cheese("campesino", 12000, 15);
		count++;
		int option;
		do {
			System.out.println("1. Listar" + "\n" + "2. Agregar queso" + "\n" + "3. Vender queso" + "\n" + "0. Salir");
			option = sc.nextInt();

			switch (option) {
			case 1:
				for (int i = 0; i < count; i++) {
					System.out.println(cheeses[i]);
				}
				break;
			case 2:
				if (count == cheeses.length) {
					System.out.println("No se pueden ingresar más quesos");
				} else {
					System.out.println("Nombre del queso: ");
					name = sc.next();
					System.out.println("Precio por kilo: ");
					priceKilo = sc.nextDouble();
					System.out.println("Kilos: ");
					kilo = sc.nextDouble();
					cheeses[count] = new Cheese(name, priceKilo, kilo);
					count++;
					System.out.println("Queso guardado");
				}
				break;
			case 3:
				boolean found = false;
				System.out.println("Nombre del queso: ");
				name = sc.next();
				System.out.println("Kilos: ");
				kilo = sc.nextDouble();
				for (int i = 0; i < count && !found; i++) {
					if (cheeses[i].getName().equals(name)) {
						found = true;
						if (cheeses[i].getStock() >= kilo) {
							cheeses[i].sell(kilo);
							System.out.println("El valor a pagar es de: " + cheeses[i].getPrice() * kilo);
						} else {
							System.out.println("No hay " + kilo + " kilos. Hay: " + cheeses[i].getStock());
						}
					}
				}
				if (!found) {
					System.out.println("No hay queso " + name);					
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

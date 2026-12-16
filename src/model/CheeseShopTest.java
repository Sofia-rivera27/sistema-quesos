package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CheeseShopTest {
	CheeseShop shop;
	
	@BeforeEach
	void setup() {
		shop = new CheeseShop();
	}

	@Test
	void findExistingCheese() {
		Cheese cheese = shop.findCheese("pera");
		assertNotNull(cheese);
	}

	@Test
	void findMissingCheese() {
		Cheese cheese = shop.findCheese("azul");
		assertNull(cheese);
	}

	@Test
	void sellWithEnoughStock() {
		boolean sold = shop.sellCheese("pera", 3);
		assertTrue(sold);
		assertEquals(5, shop.getCheese(0).getStock(), 0.001);
	}

	@Test
	void sellWithoutEnoughStock() {
		boolean sold = shop.sellCheese("pera", 100);
		assertFalse(sold);
		assertEquals(8, shop.getCheese(0).getStock(), 0.001);
	}

	@Test
	void sellMissingCheese() {
		boolean sold = shop.sellCheese("azul", 1);
		assertFalse(sold);
	}

	@Test
	void addCheese() {
		shop.addCheese("naranja", 15000, 3);
		assertEquals(4, shop.getCount());
	}

	@Test
	void noSpaceWhenFull() {
		for (int i = 0; i < 7; i++) {
			shop.addCheese("naranja", 15000, 3);
		}
		assertFalse(shop.hasSpace());
	}

	@Test
	void deleteMiddleCheese() {
		boolean deleted = shop.deleteCheese("crema");
		assertTrue(deleted);
		assertEquals(2, shop.getCount());
		assertEquals(shop.getCheese(1).getName(), "campesino");
	}

	@Test
	void deleteMissingCheese() {
		boolean deleted = shop.deleteCheese("azul");
		assertFalse(deleted);
		assertEquals(3, shop.getCount());
	}

	@Test
	void mostExpensive() {
		Cheese cheese = shop.getMostExpensive();
		assertEquals(cheese.getName(), "pera");
	}

	@Test
	void totalValue() {
		double total = shop.getTotalValue();
		assertEquals(total, 444000);
	}

}

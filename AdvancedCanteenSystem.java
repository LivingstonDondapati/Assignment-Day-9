package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class AdvancedCanteenSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		final int TEA_PRICE = 10;
		final int COFFEE_PRICE = 15;
		final int SAMOSA_PRICE = 20;
		final double TAX_RATE = 0.05;
		int teaQty = 0, coffeeQty = 0, samosaQty = 0;
		int choice;
		do {
			System.out.println("||=========== CANTEEN MENU ===========||");
			System.out.println("1. View Menu");
			System.out.println("2. Order Items");
			System.out.println("3. View Bill");
			System.out.println("4. Checkout and Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("\n--- MENU ---");
				System.out.println("1. Tea     - ₹" + TEA_PRICE);
				System.out.println("2. Coffee  - ₹" + COFFEE_PRICE);
				System.out.println("3. Samosa  - ₹" + SAMOSA_PRICE);
				break;
			case 2:
				System.out.print("Enter item number to order (1-3): ");
				int item = sc.nextInt();
				System.out.print("Enter quantity: ");
				int qty = sc.nextInt();
				if (qty <= 0) {
					System.out.println("Quantity must be greater than 0.");
					break;
				}
				switch (item) {
				case 1:
					teaQty += qty;
					System.out.println(qty + " Tea(s) added.");
					break;
				case 2:
					coffeeQty += qty;
					System.out.println(qty + " Coffee(s) added.");
					break;
				case 3:
					samosaQty += qty;
					System.out.println(qty + " Samosa(s) added.");
					break;
				default:
					System.out.println("Invalid item number.");
					break;
				}
				break;

			case 3:
				double subtotal = (teaQty * TEA_PRICE) + (coffeeQty * COFFEE_PRICE) + (samosaQty * SAMOSA_PRICE);
				double tax = subtotal * TAX_RATE;
				double total = subtotal + tax;
				System.out.println("--- BILL ---");
				if (teaQty > 0)
					System.out.println("Tea x" + teaQty + " = ₹" + (teaQty * TEA_PRICE));
				if (coffeeQty > 0)
					System.out.println("Coffee x" + coffeeQty + " = ₹" + (coffeeQty * COFFEE_PRICE));
				if (samosaQty > 0)
					System.out.println("Samosa x" + samosaQty + " = ₹" + (samosaQty * SAMOSA_PRICE));
				System.out.println("Subtotal = ₹" + subtotal);
				System.out.println("Tax (5%) = ₹" + tax);
				System.out.println("Total = ₹" + total);
				break;
			case 4:
				System.out.println("Thank you! Exiting system");

				break;

			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (choice != 4);
		sc.close();
	}

}
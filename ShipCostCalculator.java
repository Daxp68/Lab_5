// Pseudo code:
// 1. Ask user for item price
// 2. If price >= 100, shipping is free
// 3. Else, shipping is 2% of price
// 4. Output shipping cost and total cost

import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double itemPrice = 0;
        double shippingCost = 0;
        double totalCost = 0;
        String trash = "";

        System.out.print("Enter the price of the item: ");

        if (in.hasNextDouble()) {
            itemPrice = in.nextDouble();
            in.nextLine();

            if (itemPrice >= 100) {
                shippingCost = 0;
            } else {
                shippingCost = itemPrice * 0.02;
            }

            totalCost = itemPrice + shippingCost;
            System.out.println("Shipping cost: $" + shippingCost);
            System.out.println("Total cost: $" + totalCost);
        } else {
            trash = in.nextLine();
            System.out.println("You entered an invalid value: " + trash);
            System.out.println("Run the program again with a valid number.");
        }
    }
}

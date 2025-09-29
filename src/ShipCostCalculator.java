import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {
        double itemPrice = 0.0;
        final double SHIP_RATE = 0.02;
        final double FREE_SHIP_THRESHOLD = 100.0;
        double shipCost = 0.0;
        double totalCost = 0.0;
        String trash = "";

        Scanner in = new Scanner(System.in);

        System.out.println("Enter the item price: ");
        if (in.hasNextDouble()) {
            itemPrice = in.nextDouble();
            in.nextLine(); // clear the newline character

            if (itemPrice >= FREE_SHIP_THRESHOLD) {
                shipCost = 0.0;
                totalCost = itemPrice;
            } else {
                shipCost = itemPrice * SHIP_RATE;
                totalCost = itemPrice + shipCost;
            }
            System.out.printf("Item price: $%.2f\n", itemPrice);
            System.out.printf("Shipping cost: $%.2f\n", shipCost);
            System.out.printf("Total cost: $%.2f\n", totalCost);
        }
        else
        {
            trash = in.nextLine();
            System.out.println("Invalid item price: " + trash);
            System.out.println("Exiting program.");
            System.exit(0);
        }
    }
}
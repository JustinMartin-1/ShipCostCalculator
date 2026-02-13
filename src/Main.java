import java.util.Scanner;

class ShipCostCalculator {

    public static void main(String[] args) {

        double itemPrice;
        double shippingCost;
        double totalCost;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the price of the item:");

        if (scanner.hasNextDouble()) {
            itemPrice = scanner.nextDouble();

            if (itemPrice < 100) {
                shippingCost = itemPrice * 0.02;   // 2% of item price
            } else {
                shippingCost = 0.0;               // free shipping
            }

            totalCost = itemPrice + shippingCost;

            System.out.println("Shipping cost: $" + shippingCost);
            System.out.println("Total cost: $" + totalCost);
        } else {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}

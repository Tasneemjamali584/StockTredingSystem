 import java.util.Scanner;

public class StockTradingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] products = {
                "Laptop",
                "Smartphone",
                "Headphones",
                "Smart Watch",
                "Tablet"
        };

        double[] prices = {
                800.0,
                500.0,
                100.0,
                250.0,
                400.0
        };

        int[] quantityOwned = new int[products.length];

        double balance = 5000.0;
        int choice;

        do {
            System.out.println("\n===== STOCK TRADING SYSTEM =====");
            System.out.println("1. View Products");
            System.out.println("2. Buy Product");
            System.out.println("3. Sell Product");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Products:");
                    for (int i = 0; i < products.length; i++) {
                        System.out.println((i + 1) + ". " + products[i]
                                + " - $" + prices[i]);
                    }
                    break;

                case 2:
                    System.out.println("\nSelect Product to Buy:");
                    for (int i = 0; i < products.length; i++) {
                        System.out.println((i + 1) + ". " + products[i]);
                    }

                    int buyProduct = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    double buyCost = prices[buyProduct - 1] * buyQty;

                    if (buyCost <= balance) {
                        balance -= buyCost;
                        quantityOwned[buyProduct - 1] += buyQty;

                        System.out.println("Purchase Successful!");
                    } else {
                        System.out.println("Insufficient Balance!");
                    }
                    break;

                case 3:
                    System.out.println("\nSelect Product to Sell:");
                    for (int i = 0; i < products.length; i++) {
                        System.out.println((i + 1) + ". " + products[i]);
                    }

                    int sellProduct = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellQty <= quantityOwned[sellProduct - 1]) {

                        balance += prices[sellProduct - 1] * sellQty;
                        quantityOwned[sellProduct - 1] -= sellQty;

                        System.out.println("Sale Successful!");
                    } else {
                        System.out.println("Not Enough Quantity!");
                    }
                    break;

                case 4:
                    System.out.println("\n===== PORTFOLIO =====");
                    System.out.println("Balance: $" + balance);

                    for (int i = 0; i < products.length; i++) {
                        System.out.println(products[i] + " : "
                                + quantityOwned[i] + " units");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
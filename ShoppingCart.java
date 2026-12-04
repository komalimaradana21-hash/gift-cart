import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class ShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== WELCOME TO GIFT CART =====");

        System.out.print("Enter Customer Name: ");
        String customer = sc.nextLine();

        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        System.out.print("How many products? ");
        int n = sc.nextInt();

        String[] products = new String[n];
        double[] prices = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter product name: ");
            products[i] = sc.next();

            System.out.print("Enter product price: ");
            prices[i] = sc.nextDouble();

            total += prices[i];
        }

        System.out.println("\nGIFT10 - 10% (Minimum Rs.500)");
        System.out.println("SAVE20 - 20% (Minimum Rs.1000)");
        System.out.println("FEST30 - 30% (Minimum Rs.2000)");

        System.out.print("Enter coupon code: ");
        String coupon = sc.next().toUpperCase();

        double discount = 0;
        double minimum = 0;

        if (coupon.equals("GIFT10")) {
            discount = 10;
            minimum = 500;
        } else if (coupon.equals("SAVE20")) {
            discount = 20;
            minimum = 1000;
        } else if (coupon.equals("FEST30")) {
            discount = 30;
            minimum = 2000;
        }

        double savings = 0;
        String message = "No coupon applied";

        if (discount > 0 && total >= minimum) {
            savings = total * discount / 100;
            message = coupon + " applied";
        } else if (discount > 0) {
            message = "Coupon not applicable";
        } else {
            message = "Invalid coupon";
        }

        double finalPrice = total - savings;

        StringBuilder bill = new StringBuilder();

        bill.append("\n===== GIFT CART FINAL BILL =====\n");
        bill.append("Customer: ").append(customer).append("\n");
        bill.append("Order ID: ").append(orderId).append("\n");

        for (int i = 0; i < n; i++) {
            bill.append(products[i]).append(" - Rs.")
                .append(prices[i]).append("\n");
        }

        bill.append("Total: Rs.").append(total).append("\n");
        bill.append("Coupon: ").append(message).append("\n");
        bill.append("Savings: Rs.").append(savings).append("\n");
        bill.append("Final Amount: Rs.").append(finalPrice).append("\n");
        bill.append("===============================\n");

        System.out.println(bill);

        try {
            FileWriter writer = new FileWriter("orders.txt", true);
            writer.write(bill.toString());
            writer.close();

            System.out.println("Order saved successfully!");

        } catch (IOException e) {
            System.out.println("Unable to save order.");
        }

        sc.close();
    }
}
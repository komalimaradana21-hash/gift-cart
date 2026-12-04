import java.util.Scanner;
import java.time.LocalDate;

public class GiftCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== WELCOME TO GIFT CART =====");

        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        System.out.println("\nAvailable Coupons:");
        System.out.println("GIFT10 - 10% (Minimum Rs.500)");
        System.out.println("SAVE20 - 20% (Minimum Rs.1000)");
        System.out.println("FEST30 - 30% (Minimum Rs.2000)");

        System.out.print("\nEnter Coupon Code: ");
        String coupon = sc.next().toUpperCase();

        double discount = 0;
        double minimum = 0;

        LocalDate expiry = LocalDate.of(2026, 12, 31);

        if (coupon.equals("GIFT10")) {
            discount = 10;
            minimum = 500;
        } else if (coupon.equals("SAVE20")) {
            discount = 20;
            minimum = 1000;
        } else if (coupon.equals("FEST30")) {
            discount = 30;
            minimum = 2000;
        } else {
            System.out.println("Invalid Coupon!");
        }

        if (discount > 0) {

            if (LocalDate.now().isAfter(expiry)) {
                System.out.println("Coupon Expired!");

            } else if (price >= minimum) {

                double savings = price * discount / 100;
                double finalPrice = price - savings;

                System.out.println("\n===== FINAL BILL =====");
                System.out.println("Product Name: " + product);
                System.out.println("Original Price: Rs." + price);
                System.out.println("Coupon Applied: " + coupon);
                System.out.println("Discount: " + discount + "%");
                System.out.println("You Saved: Rs." + savings);
                System.out.println("Final Price: Rs." + finalPrice);
                System.out.println("Expiry Date: " + expiry);

            } else {
                System.out.println("Coupon not applicable!");
                System.out.println("Minimum Purchase: Rs." + minimum);
            }
        }

        sc.close();
    }
}
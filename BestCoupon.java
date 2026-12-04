import java.util.Scanner;

public class BestCoupon {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SMART BEST COUPON SELECTOR =====");

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        double bestDiscount = 0;
        String bestCoupon = "No Coupon";

        if (price >= 500 && price * 10 / 100 > bestDiscount) {
            bestDiscount = price * 10 / 100;
            bestCoupon = "GIFT10";
        }

        if (price >= 1000 && price * 20 / 100 > bestDiscount) {
            bestDiscount = price * 20 / 100;
            bestCoupon = "SAVE20";
        }

        if (price >= 2000 && price * 30 / 100 > bestDiscount) {
            bestDiscount = price * 30 / 100;
            bestCoupon = "FEST30";
        }

        double finalPrice = price - bestDiscount;

        System.out.println("\n===== BEST COUPON RESULT =====");
        System.out.println("Selected Coupon: " + bestCoupon);
        System.out.println("You Saved: Rs." + bestDiscount);
        System.out.println("Final Price: Rs." + finalPrice);

        sc.close();
    }
}
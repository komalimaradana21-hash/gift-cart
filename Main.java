import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       WELCOME TO GIFT CART");
            System.out.println("================================");

            System.out.println("1. Shopping Cart");
            System.out.println("2. View Previous Orders");
            System.out.println("3. Search Order");
            System.out.println("4. Cancel Order");
            System.out.println("5. Stock Management");
            System.out.println("6. Best Coupon Selector");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    ShoppingCart.main(args);
                    break;

                case 2:
                    ViewOrders.main(args);
                    break;

                case 3:
                    SearchOrder.main(args);
                    break;

                case 4:
                    CancelOrder.main(args);
                    break;

                case 5:
                    StockManagement.main(args);
                    break;

                case 6:
                    BestCoupon.main(args);
                    break;

                case 7:
                    System.out.println("Thank you for using Gift Cart!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
import java.util.Scanner;

public class StockManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] products = {"Watch", "Bag", "Shoes"};
        int[] stock = {10, 5, 8};

        System.out.println("===== GIFT CART STOCK MANAGEMENT =====");

        System.out.println("\nAvailable Products:");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i] + " - Stock: " + stock[i]);
        }

        System.out.print("\nEnter product name: ");
        String name = sc.next();

        int index = -1;

        for (int i = 0; i < products.length; i++) {
            if (products[i].equalsIgnoreCase(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Product not found!");

        } else {

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Invalid quantity!");

            } else if (quantity <= stock[index]) {

                stock[index] -= quantity;

                System.out.println("Purchase successful!");
                System.out.println("Remaining stock: " + stock[index]);

            } else {
                System.out.println("Out of Stock!");
                System.out.println("Available quantity: " + stock[index]);
            }
        }

        sc.close();
    }
}

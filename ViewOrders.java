import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ViewOrders {

    public static void main(String[] args) {

        System.out.println("===== GIFT CART ORDER HISTORY =====");

        try {
            File file = new File("orders.txt");
            Scanner reader = new Scanner(file);

            if (!reader.hasNextLine()) {
                System.out.println("No previous orders found.");
            }

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("No order history available yet.");
        }
    }
}
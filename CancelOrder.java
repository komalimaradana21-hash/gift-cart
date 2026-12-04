import java.io.*;
import java.util.Scanner;

public class CancelOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CANCEL ORDER =====");
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        File inputFile = new File("orders.txt");
        File tempFile = new File("temp.txt");

        boolean found = false;

        try {
            Scanner reader = new Scanner(inputFile);
            FileWriter writer = new FileWriter(tempFile);

            boolean skipOrder = false;

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                if (line.contains("Order ID: " + orderId)) {
                    found = true;
                    skipOrder = true;
                    continue;
                }

                if (skipOrder) {
                    if (line.contains("===============================")) {
                        skipOrder = false;
                    }
                    continue;
                }

                writer.write(line + System.lineSeparator());
            }

            reader.close();
            writer.close();

            if (found) {
                inputFile.delete();
                tempFile.renameTo(inputFile);
                System.out.println("Order cancelled successfully!");
            } else {
                tempFile.delete();
                System.out.println("Order ID not found!");
            }

        } catch (IOException e) {
            System.out.println("Error processing order.");
        }

        sc.close();
    }
}

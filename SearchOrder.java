import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SearchOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SEARCH CUSTOMER ORDER =====");

        System.out.print("Enter Order ID: ");
        String searchId = sc.nextLine();

        boolean found = false;

        try {
            File file = new File("orders.txt");
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                if (line.contains("Order ID: " + searchId)) {

                    found = true;

                    System.out.println("\nOrder Found!");

                    System.out.println(line);

                    while (reader.hasNextLine()) {

                        String nextLine = reader.nextLine();

                        System.out.println(nextLine);

                        if (nextLine.contains("===============================")) {
                            break;
                        }
                    }

                    break;
                }
            }

            reader.close();

            if (!found) {
                System.out.println("Order ID not found!");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Order history file not found!");
        }

        sc.close();
    }
}

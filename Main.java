import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // COLLECTION (ArrayList)
        ArrayList<Product> partsList = new ArrayList<>();

        try {

            System.out.println("=== Motor Parts Shop System ===");

            System.out.print("How many parts do you want to enter? ");
            int count = input.nextInt();
            input.nextLine();

            // LOOP to add multiple objects
            for (int i = 0; i < count; i++) {

                System.out.print("\nEnter part type (1 = Engine, 2 = Brake): ");
                int type = input.nextInt();
                input.nextLine();

                System.out.print("Enter part name: ");
                String name = input.nextLine();

                System.out.print("Enter part price: ");
                double price = input.nextDouble();
                input.nextLine();

                Product part;

                if (type == 1) {
                    part = new EnginePart(name, price);
                } else {
                    part = new BrakePart(name, price);
                }

                partsList.add(part); // ADD to collection
            }

            // SAVE TO FILE
            FileWriter writer = new FileWriter("parts.txt");

            for (Product p : partsList) {
                writer.write(p.getPartName() + "," + p.getPrice() + "\n");
            }

            writer.close();
            System.out.println("\nData saved to file successfully.");

            // READ FROM FILE
            System.out.println("\nReading data from file:");

            BufferedReader reader = new BufferedReader(new FileReader("parts.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Part: " + data[0] + " | Price: $" + data[1]);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            System.out.println("\nProgram finished.");
        }

        input.close();
    }
}
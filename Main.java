import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "data.txt";
        String name = "";

        try {
            File myFile = new File(fileName);
            if (myFile.exists()) {
                Scanner fileReader = new Scanner(myFile);
                if (fileReader.hasNextLine()) {
                    name = fileReader.nextLine();
                }
                fileReader.close();
            }
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }

        while (true) {
            System.out.println("CRUD NAME");
            System.out.println("1. Create Name");
            System.out.println("2. View Name");
            System.out.println("3. Update Name");
            System.out.println("4. Delete Name");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                if (!name.isEmpty()) {
                    System.out.println("Record already exists");
                } else {
                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();
                    saveToFile(fileName, name);
                }

            } else if (choice == 2) {
                if (name.isEmpty()) {
                    System.out.println("No record found.");
                } else {
                    System.out.println("Current Name: " + name);
                }

            } else if (choice == 3) {
                if (name.isEmpty()) {
                    System.out.println("No record to update");
                } else {
                    System.out.print("Enter Updated Name: ");
                    name = sc.nextLine();
                    saveToFile(fileName, name);
                    System.out.println("Update successful!");
                }

            } else if (choice == 4) {
                if (name.isEmpty()) {
                    System.out.println("Nothing to delete.");
                } else {
                    name = "";
                    saveToFile(fileName, "");
                    System.out.println("Deleted successfully.");
                }

            } else if (choice == 5) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void saveToFile(String fileName, String data) {
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write(data);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving to file.");
        }
    }
}
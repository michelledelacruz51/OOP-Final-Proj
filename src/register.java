import java.util.Scanner;

public class register extends base {

    public void start(Scanner sc) {

        String[] categories = {
                "Identification & Cards",
                "Electronics",
                "School Supplies",
                "Containers & Bottles",
                "Personal Accessories",
                "Clothing Items",
                "Miscellaneous"
        };

        // Item name
        System.out.print("Item Name: ");
        String name = sc.nextLine();
        while (name.trim().isEmpty()) {
            System.out.print("You entered nothing. Item Name: ");
            name = sc.nextLine();
        }

        // Category selection
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Item Category (1-7): ");
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number 1-7: ");
            sc.next();
        }

        int catIndex = sc.nextInt();
        sc.nextLine();

        if (catIndex < 1 || catIndex > categories.length) {
            System.out.println("Invalid category selected.");
            return;
        }

        String category = categories[catIndex - 1];

        // Description
        System.out.print("Item Description: ");
        String description = sc.nextLine();
        while (description.trim().isEmpty()) {
            System.out.print("You entered nothing. Item Description: ");
            description = sc.nextLine();
        }

        // Color
        System.out.print("Item Color: ");
        String color = sc.nextLine();
        while (color.trim().isEmpty()) {
            System.out.print("You entered nothing. Item Color: ");
            color = sc.nextLine();
        }

        // Brand
        System.out.print("Item Brand: ");
        String brand = sc.nextLine();
        while (brand.trim().isEmpty()) {
            System.out.print("You entered nothing. Item Brand: ");
            brand = sc.nextLine();
        }

        // Distinguishing marks
        System.out.print("Item Distinguishing Marks: ");
        String marks = sc.nextLine();
        while (marks.trim().isEmpty()) {
            System.out.print("You entered nothing. Distinguishing Marks: ");
            marks = sc.nextLine();
        }

        // Found date
        System.out.print("Date Found: ");
        String foundDate = sc.nextLine();
        while (foundDate.trim().isEmpty()) {
            System.out.print("You entered nothing. Date Found: ");
            foundDate = sc.nextLine();
        }

        // Found location
        System.out.print("Location Found: ");
        String foundLocation = sc.nextLine();
        while (foundLocation.trim().isEmpty()) {
            System.out.print("You entered nothing. Location Found: ");
            foundLocation = sc.nextLine();
        }

        // Storage location
        System.out.print("Storage Location: ");
        String storageLocation = sc.nextLine();
        while (storageLocation.trim().isEmpty()) {
            System.out.print("You entered nothing. Storage Location: ");
            storageLocation = sc.nextLine();
        }

        // Verification
        System.out.print("Verification Question: ");
        String question = sc.nextLine();

        System.out.print("Verification Answer: ");
        String answer = sc.nextLine();

        addFoundItem(
                name,
                category,
                description,
                color,
                brand,
                marks,
                foundDate,
                foundLocation,
                storageLocation,
                question,
                answer
        );

        System.out.println("✔ Item successfully registered.");
    }
}

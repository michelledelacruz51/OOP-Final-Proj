import java.util.Scanner;

public class report extends base {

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
        System.out.print("Description / Details: ");
        String description = sc.nextLine();
        while (description.trim().isEmpty()) {
            System.out.print("You entered nothing. Description / Details: ");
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

        // When lost
        System.out.print("When It Was Lost: ");
        String when = sc.nextLine();
        while (when.trim().isEmpty()) {
            System.out.print("You entered nothing. When It Was Lost: ");
            when = sc.nextLine();
        }

        // Where lost
        System.out.print("Where It Was Lost: ");
        String where = sc.nextLine();
        while (where.trim().isEmpty()) {
            System.out.print("You entered nothing. Where It Was Lost: ");
            where = sc.nextLine();
        }

        // Student name
        System.out.print("Student Name: ");
        String student = sc.nextLine();
        while (student.trim().isEmpty()) {
            System.out.print("You entered nothing. Student Name: ");
            student = sc.nextLine();
        }

        // SR code
        System.out.print("Student SR-Code: ");
        String srCode = sc.nextLine();
        while (srCode.trim().isEmpty()) {
            System.out.print("You entered nothing. Student SR-Code: ");
            srCode = sc.nextLine();
        }

        // G-suite
        System.out.print("G-Suite: ");
        String gSuite = sc.nextLine();
        while (gSuite.trim().isEmpty()) {
            System.out.print("You entered nothing. G-Suite: ");
            gSuite = sc.nextLine();
        }

        // ✅ ADD LOST ITEM SAFELY (ONE METHOD)
        addLostItem(
                name,
                category,
                description,
                color,
                brand,
                when,
                where,
                student,
                srCode,
                gSuite
        );

        System.out.println("✔ Lost item successfully reported.");
    }
}

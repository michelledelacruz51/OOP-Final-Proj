import java.util.Scanner;

public class view extends base {

    public void start(Scanner sc) {

        System.out.println("\n===== VIEW MENU =====");
        System.out.println("1. View Found Items");
        System.out.println("2. View Lost Items");
        System.out.println("3. View Pending Claims");
        System.out.print("Choose option: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            sc.nextLine();
            return;
        }

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                viewFoundItems();
                break;
            case 2:
                viewLostItems();
                break;
            case 3:
                viewPendingClaims();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}

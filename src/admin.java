import java.util.Scanner;

public class admin extends base {

    public void start(Scanner sc) {

        System.out.println("\n===== PENDING CLAIMS =====");

        boolean hasPending = false;

        // Display pending claims safely
        for (int i = 0; i < getItem_name().size(); i++) {

            if (i < getClaimStatus().size()
                    && getClaimStatus().get(i).equalsIgnoreCase("Pending")) {

                String claimant =
                        (i < getClaimantName().size())
                                ? getClaimantName().get(i)
                                : "Unknown";

                System.out.println((i + 1) + ". "
                        + getItem_name().get(i)
                        + " | Claimed by: " + claimant);

                hasPending = true;
            }
        }

        if (!hasPending) {
            System.out.println("No pending claims.");
            return;
        }

        // Get item ID safely
        System.out.print("Enter item ID to approve/reject: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            sc.nextLine(); // clear buffer
            return;
        }

        int id = sc.nextInt() - 1;
        sc.nextLine(); // consume newline

        if (id < 0 || id >= getItem_name().size()) {
            System.out.println("Invalid item ID.");
            return;
        }

        if (!getClaimStatus().get(id).equalsIgnoreCase("Pending")) {
            System.out.println("This item is not pending approval.");
            return;
        }

        // Approve or reject
        System.out.print("Approve or Reject? (a/r): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("a")) {

            removeFoundItem(id);
            System.out.println("✔ Item has been CLAIMED and removed from the system.");

        } else if (choice.equalsIgnoreCase("r")) {

            getClaimStatus().set(id, "Available");
            getClaimantName().set(id, "None");
            System.out.println("Claim rejected.");

        } else {
            System.out.println("Invalid choice.");
        }
    }
}

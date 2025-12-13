import java.util.Scanner;

public class claim extends base {

    public void start(Scanner sc) {

        // No items to claim
        if (getItem_name().isEmpty()) {
            System.out.println("No items available for claim.");
            return;
        }

        System.out.println("\n===== CLAIMABLE ITEMS =====");

        for (int i = 0; i < getItem_name().size(); i++) {

            String status = (i < getClaimStatus().size())
                    ? getClaimStatus().get(i)
                    : "Unknown";

            System.out.println((i + 1) + ". "
                    + getItem_name().get(i)
                    + " | Status: " + status);
        }

        // Select item
        System.out.print("Enter item number to claim: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt() - 1;
        sc.nextLine(); // consume newline

        if (id < 0 || id >= getItem_name().size()) {
            System.out.println("Invalid item number.");
            return;
        }

        if (id >= getClaimStatus().size()
                || !getClaimStatus().get(id).equalsIgnoreCase("Available")) {
            System.out.println("⚠ This item cannot be claimed.");
            return;
        }

        // Claimant name
        System.out.print("Your name: ");
        String name = sc.nextLine();
        while (name.trim().isEmpty()) {
            System.out.print("You entered nothing. Your name: ");
            name = sc.nextLine();
        }

        // Verification
        if (id >= getVerificationQuestion().size()
                || id >= getVerificationAnswer().size()) {
            System.out.println("Verification data missing. Claim denied.");
            return;
        }

        System.out.println("Verification Question: "
                + getVerificationQuestion().get(id));
        System.out.print("Your Answer: ");
        String ans = sc.nextLine();

        if (ans.equalsIgnoreCase(getVerificationAnswer().get(id))) {
            getClaimStatus().set(id, "Pending");
            getClaimantName().set(id, name);
            System.out.println("✔ Correct answer. Claim is now PENDING.");
        } else {
            System.out.println("✖ Wrong answer. Claim denied.");
        }
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        register sr = new register();
        report rp = new report();
        search search = new search();
        claim cl = new claim();
        admin ad = new admin();
        view vw = new view();


        do {
            System.out.println("\n===== MAIN MENU =====");

            String[] elements = {"Register", "Report", "Search", "Claim", "Admin", "View"};
            for (int i = 0; i < elements.length; i++) {
                System.out.println((i + 1) + ". " + elements[i]);
            }

            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number between 1 and 5.");
                input.nextLine();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n[Register]");
                    sr.start(input);
                    break;

                case 2:
                    System.out.println("\n[Report Lost Item]");
                    rp.start(input);
                    break;

                case 3:
                    System.out.println("\n[Search]");
                    search.Search_bar(input);
                    break;

                case 4:
                    System.out.println("\n[Claim Item]");
                    cl.start(input);
                    break;

                case 5:
                    System.out.println("\n[Admin]");
                    ad.start(input);
                    break;
                case 6:
                    System.out.println("View selected");
                    vw.start(input);
                    break;


                default:
                    System.out.println("Invalid choice. Please select 1–6.");
            }
            System.out.print("\nAgain? (y/n): ");
            String again = input.nextLine();

            if (again.equalsIgnoreCase("n") || again.equalsIgnoreCase("no")) {
                System.out.println("Goodbye!");
                break;
            }

        } while (true);

        input.close();
    }
}

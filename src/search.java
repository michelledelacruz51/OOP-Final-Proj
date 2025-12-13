import java.util.Scanner;

public class search {

    public void Search_bar(Scanner sc) {

        System.out.print("Please enter the name of the item you would like to search for: ");
        String item = sc.nextLine();

        // Prevent empty input
        while (item.trim().isEmpty()) {
            System.out.print("You entered nothing. Item Name: ");
            item = sc.nextLine();
        }

        // POLYMORPHISM HERE
        SearchStrategy foundSearch = new FoundItemSearch();
        SearchStrategy lostSearch = new LostItemSearch();

        foundSearch.search(item);  // searches FOUND items
        lostSearch.search(item);   // searches LOST items
    }
}

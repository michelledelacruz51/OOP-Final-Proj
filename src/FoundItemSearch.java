public class FoundItemSearch extends SearchStrategy {

    @Override
    public void search(String keyword) {

        boolean found = false;

        for (int i = 0; i < base.getItem_name().size(); i++) {

            if (base.getItem_name().get(i).equalsIgnoreCase(keyword)) {

                System.out.println("\n[FOUND ITEM]");
                System.out.println("Name: " + base.getItem_name().get(i));
                System.out.println("Category: " + base.getCategory().get(i));
                System.out.println("Color: " + base.getItem_Color().get(i));
                System.out.println("Brand: " + base.getItem_Brand().get(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching FOUND items.");
        }
    }
}

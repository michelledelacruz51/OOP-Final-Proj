public class LostItemSearch extends SearchStrategy {

    @Override
    public void search(String keyword) {

        boolean found = false;

        for (int i = 0; i < base.getItem_name_lost().size(); i++) {

            if (base.getItem_name_lost().get(i).equalsIgnoreCase(keyword)) {

                System.out.println("\n[LOST ITEM]");
                System.out.println("Name: " + base.getItem_name_lost().get(i));
                System.out.println("Category: " + base.getItem_Category_lost().get(i));
                System.out.println("Color: " + base.getColor_lost().get(i));
                System.out.println("Brand: " + base.getBrand_lost().get(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching LOST items.");
        }
    }
}

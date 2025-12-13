import java.util.ArrayList;

public class base {

    /* =========================
       FOUND ITEMS (REGISTER)
       ========================= */

    private static final ArrayList<String> item_name = new ArrayList<>();
    private static final ArrayList<String> category = new ArrayList<>();
    private static final ArrayList<String> Description = new ArrayList<>();
    private static final ArrayList<String> Item_Color = new ArrayList<>();
    private static final ArrayList<String> Item_Brand = new ArrayList<>();
    private static final ArrayList<String> Item_Distinguishing_Marks = new ArrayList<>();
    private static final ArrayList<String> Found_Date = new ArrayList<>();
    private static final ArrayList<String> Found_Location = new ArrayList<>();
    private static final ArrayList<String> Storage_Location = new ArrayList<>();

    /* =========================
       CLAIM SYSTEM
       ========================= */

    private static final ArrayList<String> Verification_Question = new ArrayList<>();
    private static final ArrayList<String> Verification_Answer = new ArrayList<>();
    private static final ArrayList<String> Claim_Status = new ArrayList<>();
    private static final ArrayList<String> Claimant_Name = new ArrayList<>();

    /* =========================
       LOST ITEMS (REPORT)
       ========================= */

    private static final ArrayList<String> Item_name_lost = new ArrayList<>();
    private static final ArrayList<String> Item_Category_lost = new ArrayList<>();
    private static final ArrayList<String> Description_lost = new ArrayList<>();
    private static final ArrayList<String> Color_lost = new ArrayList<>();
    private static final ArrayList<String> Brand_lost = new ArrayList<>();
    private static final ArrayList<String> When = new ArrayList<>();
    private static final ArrayList<String> Where = new ArrayList<>();
    private static final ArrayList<String> Student_Name_lost = new ArrayList<>();
    private static final ArrayList<String> SR_code_lost = new ArrayList<>();
    private static final ArrayList<String> g_suite_lost = new ArrayList<>();

    /* =========================
       GETTERS (FOUND ITEMS)
       ========================= */

    public static ArrayList<String> getItem_name() { return item_name; }
    public static ArrayList<String> getCategory() { return category; }
    public static ArrayList<String> getDescription() { return Description; }
    public static ArrayList<String> getItem_Color() { return Item_Color; }
    public static ArrayList<String> getItem_Brand() { return Item_Brand; }
    public static ArrayList<String> getItem_Distinguishing_Marks() { return Item_Distinguishing_Marks; }
    public static ArrayList<String> getFound_Date() { return Found_Date; }
    public static ArrayList<String> getFound_Location() { return Found_Location; }
    public static ArrayList<String> getStorage_Location() { return Storage_Location; }

    /* =========================
       GETTERS (CLAIM)
       ========================= */

    public static ArrayList<String> getVerificationQuestion() { return Verification_Question; }
    public static ArrayList<String> getVerificationAnswer() { return Verification_Answer; }
    public static ArrayList<String> getClaimStatus() { return Claim_Status; }
    public static ArrayList<String> getClaimantName() { return Claimant_Name; }

    /* =========================
       GETTERS (LOST ITEMS)
       ========================= */

    public static ArrayList<String> getItem_name_lost() { return Item_name_lost; }
    public static ArrayList<String> getItem_Category_lost() { return Item_Category_lost; }
    public static ArrayList<String> getDescription_lost() { return Description_lost; }
    public static ArrayList<String> getColor_lost() { return Color_lost; }
    public static ArrayList<String> getBrand_lost() { return Brand_lost; }
    public static ArrayList<String> getWhen() { return When; }
    public static ArrayList<String> getWhere() { return Where; }
    public static ArrayList<String> getStudent_Name_lost() { return Student_Name_lost; }
    public static ArrayList<String> getSR_code_lost() { return SR_code_lost; }
    public static ArrayList<String> getG_suite_lost() { return g_suite_lost; }

    /* =========================
       SAFE ADD METHODS
       ========================= */

    // Add FOUND item safely (recommended)
    public void addFoundItem(
            String name,
            String categoryValue,
            String description,
            String color,
            String brand,
            String marks,
            String foundDate,
            String foundLocation,
            String storageLocation,
            String question,
            String answer
    ) {
        item_name.add(name);
        category.add(categoryValue);
        Description.add(description);
        Item_Color.add(color);
        Item_Brand.add(brand);
        Item_Distinguishing_Marks.add(marks);
        Found_Date.add(foundDate);
        Found_Location.add(foundLocation);
        Storage_Location.add(storageLocation);

        Verification_Question.add(question);
        Verification_Answer.add(answer);
        Claim_Status.add("Available");
        Claimant_Name.add("None");
    }

    // Add LOST item safely
    public void addLostItem(
            String name,
            String categoryValue,
            String description,
            String color,
            String brand,
            String whenLost,
            String whereLost,
            String student,
            String srCode,
            String gSuite
    ) {
        Item_name_lost.add(name);
        Item_Category_lost.add(categoryValue);
        Description_lost.add(description);
        Color_lost.add(color);
        Brand_lost.add(brand);
        When.add(whenLost);
        Where.add(whereLost);
        Student_Name_lost.add(student);
        SR_code_lost.add(srCode);
        g_suite_lost.add(gSuite);
    }

    /* =========================
       DISPLAY METHODS
       ========================= */

    public void display() {
        if (item_name.isEmpty()) {
            System.out.println("No registered (found) items.");
            return;
        }

        for (int i = 0; i < item_name.size(); i++) {
            System.out.println("ID: " + (i + 1));
            System.out.println("Name: " + item_name.get(i));
            System.out.println("Category: " + category.get(i));
            System.out.println("Description: " + Description.get(i));
            System.out.println("Color: " + Item_Color.get(i));
            System.out.println("Brand: " + Item_Brand.get(i));
            System.out.println("Marks: " + Item_Distinguishing_Marks.get(i));
            System.out.println("Found Date: " + Found_Date.get(i));
            System.out.println("Found Location: " + Found_Location.get(i));
            System.out.println("Storage Location: " + Storage_Location.get(i));
            System.out.println("Status: " + Claim_Status.get(i));
            System.out.println("------------------------------");
        }
    }

    public void display_lost() {
        if (Item_name_lost.isEmpty()) {
            System.out.println("No reported lost items.");
            return;
        }

        for (int i = 0; i < Item_name_lost.size(); i++) {
            System.out.println("ID: " + (i + 1));
            System.out.println("Name: " + Item_name_lost.get(i));
            System.out.println("Category: " + Item_Category_lost.get(i));
            System.out.println("Description: " + Description_lost.get(i));
            System.out.println("Color: " + Color_lost.get(i));
            System.out.println("Brand: " + Brand_lost.get(i));
            System.out.println("When: " + When.get(i));
            System.out.println("Where: " + Where.get(i));
            System.out.println("Student Name: " + Student_Name_lost.get(i));
            System.out.println("SR Code: " + SR_code_lost.get(i));
            System.out.println("G-Suite: " + g_suite_lost.get(i));
            System.out.println("------------------------------");
        }
    }

    public void removeFoundItem(int index) {

        if (index < 0 || index >= item_name.size()) {
            return;
        }

        item_name.remove(index);
        category.remove(index);
        Description.remove(index);
        Item_Color.remove(index);
        Item_Brand.remove(index);
        Item_Distinguishing_Marks.remove(index);
        Found_Date.remove(index);
        Found_Location.remove(index);
        Storage_Location.remove(index);

        Verification_Question.remove(index);
        Verification_Answer.remove(index);
        Claim_Status.remove(index);
        Claimant_Name.remove(index);
    }

    // ================= VIEW METHODS =================

    public void viewFoundItems() {
        if (getItem_name().isEmpty()) {
            System.out.println("No found items available.");
            return;
        }

        System.out.println("\n===== FOUND ITEMS =====");
        for (int i = 0; i < getItem_name().size(); i++) {
            System.out.println("ID: " + (i + 1));
            System.out.println("Name: " + getItem_name().get(i));
            System.out.println("Category: " + getCategory().get(i));
            System.out.println("Color: " + getItem_Color().get(i));
            System.out.println("Brand: " + getItem_Brand().get(i));
            System.out.println("Status: " + getClaimStatus().get(i));
            System.out.println("----------------------");
        }
    }

    public void viewLostItems() {
        if (getItem_name_lost().isEmpty()) {
            System.out.println("No lost items reported.");
            return;
        }

        System.out.println("\n===== LOST ITEMS =====");
        for (int i = 0; i < getItem_name_lost().size(); i++) {
            System.out.println("ID: " + (i + 1));
            System.out.println("Name: " + getItem_name_lost().get(i));
            System.out.println("Category: " + getItem_Category_lost().get(i));
            System.out.println("Color: " + getColor_lost().get(i));
            System.out.println("Brand: " + getBrand_lost().get(i));
            System.out.println("Reported by: " + getStudent_Name_lost().get(i));
            System.out.println("----------------------");
        }
    }

    public void viewPendingClaims() {
        boolean hasPending = false;

        System.out.println("\n===== PENDING CLAIMS =====");
        for (int i = 0; i < getClaimStatus().size(); i++) {
            if (getClaimStatus().get(i).equalsIgnoreCase("Pending")) {
                System.out.println((i + 1) + ". "
                        + getItem_name().get(i)
                        + " | Claimed by: "
                        + getClaimantName().get(i));
                hasPending = true;
            }
        }

        if (!hasPending) {
            System.out.println("No pending claims.");
        }
    }


}

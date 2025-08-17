import java.util.*;

class MenuItem {
    String name;
    double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class MehfilRestaurant1 {

    // Menu databases
    static Map<Integer, MenuItem> menuForVegItems = new HashMap<>();
    static Map<Integer, MenuItem> menuForNonVegItems = new HashMap<>();

    // Static block to initialize menu
    static {
        // Veg menu
        menuForVegItems.put(1, new MenuItem("Veg Biryani", 180.0));
        menuForVegItems.put(2, new MenuItem("Mushroom Biryani", 340.0));
        menuForVegItems.put(3, new MenuItem("Paneer Biryani", 250.0));
        menuForVegItems.put(4, new MenuItem("Veg Fried Rice", 60.0));
        menuForVegItems.put(5, new MenuItem("Manchurian Fried Rice", 70.0));
        menuForVegItems.put(6, new MenuItem("Paneer Fried Rice", 250.0));

        // Non-Veg menu
        menuForNonVegItems.put(1, new MenuItem("Fry-Piece Biryani", 200.0));
        menuForNonVegItems.put(2, new MenuItem("Chicken Biryani", 250.0));
        menuForNonVegItems.put(3, new MenuItem("Juicy Mutton Biryani", 400.0));
        menuForNonVegItems.put(4, new MenuItem("Mutton Biryani", 180.0));
        menuForNonVegItems.put(5, new MenuItem("Prawns Biryani", 180.0));
        menuForNonVegItems.put(6, new MenuItem("Egg Biryani", 180.0));
        menuForNonVegItems.put(7, new MenuItem("Egg Fried Rice", 340.0));
        menuForNonVegItems.put(8, new MenuItem("Chicken-Dum Biryani", 250.0));
    }

    public static void displayMenu() {
        System.out.println("\n----- Non-Veg Menu -----");
        for (Map.Entry<Integer, MenuItem> entry : menuForNonVegItems.entrySet()) {
            System.out.printf("%d. %s -  Rs.%.2f\n", entry.getKey(), entry.getValue().name, entry.getValue().price);
        }

        System.out.println("\n----- Veg Menu -----");
        for (Map.Entry<Integer, MenuItem> entry : menuForVegItems.entrySet()) {
            System.out.printf("%d. %s -  Rs.%.2f\n", entry.getKey(), entry.getValue().name, entry.getValue().price);
        }
    }

    public static void choosenFromMenu(int[] num) {
        System.out.println("Ordered Item Numbers: " + Arrays.toString(num));
    }

    public static void totalBill(int[] orderedItems, Map<Integer, MenuItem> menu) {
        double total = 0;
        System.out.println("\n------- BILL SUMMARY -------");
        for (int itemId : orderedItems) {
            MenuItem item = menu.get(itemId);
            if (item != null) {
                System.out.println(item.name + " -  Rs." + item.price);
                total += item.price;
            } else {
                System.out.println("Invalid item ID: " + itemId);
            }
        }
        System.out.println("-----------------------------");
        System.out.println("Total:  Rs." + total);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Mehfil Restaurant!");

        System.out.print("Please enter your mobile number: ");
        String mobile = sc.next();

        System.out.print("Are you ordering Veg or Non-Veg? (Enter 'veg' or 'nonveg'): ");
        String category = sc.next().toLowerCase();

        Map<Integer, MenuItem> selectedMenu;
        if (category.equals("veg")) {
            selectedMenu = menuForVegItems;
        } else if (category.equals("nonveg")) {
            selectedMenu = menuForNonVegItems;
        } else {
            System.out.println("Invalid category. Please restart the order.");
            return;
        }

        displayMenu();

        System.out.print("How many items do you want to order? ");
        int size = sc.nextInt();
        int[] num = new int[size];

        System.out.println("Please enter the item numbers:");
        for (int i = 0; i < num.length; i++) {
            System.out.print("Item " + (i + 1) + ": ");
            num[i] = sc.nextInt();
        }

        choosenFromMenu(num);
        totalBill(num, selectedMenu);

        System.out.println("\nA message has been sent to " + mobile + " with your bill summary.");
        sc.close();
    }
}


import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Product> products = new ArrayList<>();
    static HashSet<String> categories = new HashSet<>();
    static LinkedHashSet<String> recent = new LinkedHashSet<>();
    static HashMap<Integer, Integer> inventory = new HashMap<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Manage Categories");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Recently Added Products");
            System.out.println("11. Inventory Report");
            System.out.println("12. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: displayProducts(); break;
                case 3: searchProduct(); break;
                case 4: updateQuantity(); break;
                case 5: sellProduct(); break;
                case 6: removeProduct(); break;
                case 7: manageCategories(); break;
                case 8: System.out.println(categories); break;
                case 9: sortedCategories(); break;
                case 10: manageRecent(); break;
                case 11: report(); break;
                case 12: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 12);

        sc.close();
    }

    static Product findProduct(int id) {
        for (Product p : products)
            if (p.id == id) return p;
        return null;
    }

    static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID Already Exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        if (price <= 0 || quantity < 0) {
            System.out.println("Invalid Price or Quantity!");
            return;
        }

        products.add(new Product(id, name, category, price));
        inventory.put(id, quantity);
        categories.add(category);
        recent.add(name);

        System.out.println("Product Added Successfully!");
    }

    static void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No Products Found!");
            return;
        }

        System.out.println("\nID\tName\tCategory\tPrice\tQuantity");

        for (Product p : products)
            System.out.println(p.id + "\t" + p.name + "\t" +
                    p.category + "\t" + p.price + "\t" +
                    inventory.get(p.id));

        System.out.println("Total Products: " + products.size());
    }

    static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product Not Found!");
        } else {
            System.out.println("ID: " + p.id);
            System.out.println("Name: " + p.name);
            System.out.println("Category: " + p.category);
            System.out.println("Price: " + p.price);
            System.out.println("Quantity: " + inventory.get(id));
        }
    }

    static void updateQuantity() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter New Quantity: ");
        int quantity = sc.nextInt();

        if (quantity < 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        inventory.put(id, quantity);
        System.out.println("Quantity Updated Successfully!");
    }

    static void sellProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter Quantity Sold: ");
        int sold = sc.nextInt();

        int available = inventory.get(id);

        if (sold <= 0 || sold > available) {
            System.out.println("Invalid Quantity or Insufficient Stock!");
            return;
        }

        inventory.put(id, available - sold);

        System.out.println("Sale Completed Successfully!");
        System.out.println("Remaining Quantity: " + inventory.get(id));
    }

    static void removeProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product Not Found!");
            return;
        }

        products.remove(p);
        inventory.remove(id);

        boolean nameUsed = false, categoryUsed = false;

        for (Product item : products) {
            if (item.name.equals(p.name)) nameUsed = true;
            if (item.category.equals(p.category)) categoryUsed = true;
        }

        if (!nameUsed) recent.remove(p.name);
        if (!categoryUsed) categories.remove(p.category);

        System.out.println("Product Removed Successfully!");
    }

    static void manageCategories() {

        System.out.println("1. Add Category");
        System.out.println("2. Remove Category");
        System.out.println("3. Search Category");

        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        switch (choice) {
            case 1:
                System.out.println(categories.add(category)
                        ? "Category Added!" : "Category Already Exists!");
                break;

            case 2:
                for (Product p : products) {
                    if (p.category.equals(category)) {
                        System.out.println("Category Is In Use!");
                        return;
                    }
                }
                System.out.println(categories.remove(category)
                        ? "Category Removed!" : "Category Not Found!");
                break;

            case 3:
                System.out.println(categories.contains(category)
                        ? "Category Found!" : "Category Not Found!");
                break;

            default:
                System.out.println("Invalid Choice!");
        }
    }

    static void sortedCategories() {

        if (categories.isEmpty()) {
            System.out.println("No Categories Found!");
            return;
        }

        TreeSet<String> sorted = new TreeSet<>(categories);

        System.out.println("Sorted: " + sorted);
        System.out.println("First: " + sorted.first());
        System.out.println("Last: " + sorted.last());
        System.out.println("Descending: " + sorted.descendingSet());
    }

    static void manageRecent() {

        System.out.println("1. Display Recent Products");
        System.out.println("2. Search Product");
        System.out.println("3. Remove Product Name");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.println(recent);
        } else if (choice == 2 || choice == 3) {

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            if (choice == 2) {
                System.out.println(recent.contains(name)
                        ? "Product Found!" : "Product Not Found!");
            } else {
                for (Product p : products) {
                    if (p.name.equals(name)) {
                        System.out.println("Product Exists In Inventory!");
                        return;
                    }
                }

                System.out.println(recent.remove(name)
                        ? "Product Removed!" : "Product Not Found!");
            }

        } else {
            System.out.println("Invalid Choice!");
        }
    }

    static void report() {

        if (products.isEmpty()) {
            System.out.println("No Products Found!");
            return;
        }

        int total = 0, highest = -1;
        Product top = null;

        displayProducts();

        System.out.println("\nProducts With Quantity Below 5:");

        for (Product p : products) {

            int quantity = inventory.get(p.id);
            total += quantity;

            if (quantity < 5)
                System.out.println(p.name + " - " + quantity);

            if (quantity > highest) {
                highest = quantity;
                top = p;
            }
        }

        System.out.println("Total Product Units: " + total);
        System.out.println("Highest Stock Product: " + top.name);
        System.out.println("Highest Quantity: " + highest);
        System.out.println("Unique Categories: " + categories.size());
        System.out.println(categories);
    }
}

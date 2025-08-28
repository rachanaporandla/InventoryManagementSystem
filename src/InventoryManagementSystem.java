import java.util.*;

public class InventoryManagementSystem {
    private final static Map<Integer, Supplier> suppliers = new HashMap<>();
    private final static Map<Integer, Product> products = new HashMap<>();
    private static int supplierCounter = 1;
    private static int productCounter = 1;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Inventory Management System ");
            System.out.println("1. Add Supplier");
            System.out.println("2. Add Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Search Product");
            System.out.println("5. View All Products");
            System.out.println("6. Delete Product");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                addSupplier(sc);
            } else if (choice == 2) {
                addProduct(sc);
            } else if (choice == 3) {
                updateStock(sc);
            } else if (choice == 4) {
                searchProduct(sc);
            } else if (choice == 5) {
                viewAllProducts();
            } else if (choice == 6) {
                deleteProduct(sc);
            } else if (choice == 7) {
                System.out.println("Exiting... Thank you!");
            } else {
                System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }
    private static void addSupplier(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        Supplier supplier = new Supplier(supplierCounter++, name, contact, email, address);
        suppliers.put(supplier.getSupplierID(), supplier);

        System.out.println("Supplier added successfully! ID = " + supplier.getSupplierID());
    }
    private static void addProduct(Scanner sc) {
        if (suppliers.isEmpty()) {
            System.out.println("No suppliers available! Add supplier first.");
            return;
        }
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Category (Electronics/Clothing/Food/Books): ");
        String category = sc.nextLine();
        System.out.print("Enter Supplier ID: ");
        int supplierID = sc.nextInt();
        if (!suppliers.containsKey(supplierID)) {
            System.out.println("Invalid Supplier ID!");
            return;
        }
        Product product = new Product(productCounter++, supplierID, name, price, quantity, category);
        products.put(product.getProductID(), product);
        System.out.println("Product added successfully! ID = " + product.getProductID());
    }
    private static void updateStock(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int productID = sc.nextInt();
        if (!products.containsKey(productID)) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Enter Quantity to Add/Remove (+/-): ");
        int qty = sc.nextInt();
        Product product = products.get(productID);
        product.setQuantity(product.getQuantity() + qty);
        System.out.println("Stock updated! New Quantity = " + product.getQuantity());
    }
    private static void searchProduct(Scanner sc) {
        System.out.print("Search by (1) ID or (2) Name: ");
        int option = sc.nextInt();
        sc.nextLine();
        if (option == 1) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            Product product = products.get(id);
            if (product != null) {
                System.out.println(product);
                System.out.println("Supplier: " + suppliers.get(product.getSupplierID()));
            } else {
                System.out.println("Product not found!");
            }
        } else if (option == 2) {
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            for (Product product : products.values()) {
                if (product.getName().equalsIgnoreCase(name)) {
                    System.out.println(product);
                    System.out.println("Supplier: " + suppliers.get(product.getSupplierID()));
                    return;
                }
            }
            System.out.println("Product not found!");
        }
    }
    private static void viewAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        for (Product product : products.values()) {
            System.out.println(product);
            System.out.println("Supplier: " + suppliers.get(product.getSupplierID()));
            System.out.println("-");
        }
    }
    private static void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();
        if (products.containsKey(id)) {
            products.remove(id);
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }
}

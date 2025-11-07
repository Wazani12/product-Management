package productManagement;

import java.util.Scanner;

// has-a Product

public class StockManager {
    private Product product;
    private Scanner sc;


    public StockManager() {
        this.product = null;
        this.sc = new Scanner(System.in);
    }


    public void run() {
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n=== STOCK MANAGEMENT SYSTEM ===");
            System.out.println("1. Add a product");
            System.out.println("2. Edit the product");
            System.out.println("3. Delete the product");
            System.out.println("4. Display the product");
            System.out.println("5. Calculate total value");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    editProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    displayProduct();
                    break;
                case 5:
                    calculateTotalValue();
                    break;
                case 0:
                    System.out.println("Program ended.");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
                    break;
            }
        }

        sc.close();
    }

    private void addProduct() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());
        System.out.print("Is this product a food item? (yes/no): ");
        String answer = sc.nextLine();


        answer = answer.toLowerCase();

        if (answer.equals("yes")) {
            System.out.print("Expiration Date: ");
            String date = sc.nextLine();
            product = new FoodProduct(id, name, price, qty, date);
        } else {
            product = new Product(id, name, price, qty);
        }

        System.out.println("Product added successfully!");
    }

    private void editProduct() {
        if (product != null) {
            System.out.print("New name: ");
            product.setName(sc.nextLine());

            System.out.print("New price: ");
            product.setPrice(Double.parseDouble(sc.nextLine()));

            System.out.print("New quantity: ");
            product.setQuantity(Integer.parseInt(sc.nextLine()));

            System.out.println("Product updated!");
        } else {
            System.out.println("No product to edit.");
        }
    }

    private void deleteProduct() {
        if (product != null) {
            product = null;
            System.out.println("Product deleted!");
        } else {
            System.out.println("No product to delete.");
        }
    }

    private void displayProduct() {
        if (product != null) {
            product.display();
        } else {
            System.out.println("No product found.");
        }
    }

    private void calculateTotalValue() {
        if (product != null) {
            System.out.println("Total stock value: " + product.totalValue() + " MAD");
        } else {
            System.out.println("No product to calculate value.");
        }
    }
}

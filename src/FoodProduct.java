package productManagement;

// is-a Product

public class FoodProduct extends Product {
    private String expirationDate;

    public FoodProduct(int id, String name, double price, int quantity, String expirationDate) {
        super(id, name, price, quantity);
        this.expirationDate = expirationDate;
    }

    public String getExpirationDate() { return expirationDate; }
    public void setExpirationDate(String expirationDate) { this.expirationDate = expirationDate; }

    @Override
    public void display() {
        super.display();
        System.out.println("Expiration Date: " + expirationDate);
    }
}


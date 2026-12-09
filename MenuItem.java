// Parent class
public class MenuItem {
    // MenuItem fields. These fields are private.
    private String item;
    private double price;

    // Constructor
    public MenuItem(String item, double price) {
        this.item = item;
        this.price = price;
    }

    // Getters
    public String getItem() {
        return item;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setItem(String item) {
        this.item = item;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // toString()
    public void toString() {
        System.out.println("Item: " + item);
        System.out.println("Price: $" + price);
    }
}

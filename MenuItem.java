// Parent class
public class MenuItem {
    // MenuItem fields. These fields are private.
    private String item;
    private double price;

    // Constructor
    public MenuItem(String item, double price) {
        this.item = item;
        this.price = price;
    }//ends our MenuItem constructor

    // Getters
    public String getItem() {
        return item;
    }//ends our getItem

    public double getPrice() {
        return price;
    }//ends our getPrice

    // Setters
    public void setItem(String item) {
        this.item = item;
    }//ends our setItem

    public void setPrice(double price) {
        this.price = price;
    }//ends our setPrice

    // toString()
    public void toString() {
        System.out.println("Item: " + item);
        System.out.println("Price: $" + price);
    }//ends our toString
}//ends our MenuItem class

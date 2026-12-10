import org.w3c.dom.ls.LSOutput;

public class Burger extends MenuItem{
    // Burger-specific fields. These fields are private.
    private String size;
    private String bun;
    private String toppings;

    // Full Burger constructor.
    // Use super(item, price) to call the parent constructor.
    public Burger(String item, double price, String size, String bun, String toppings) {
        super(item, price);

        this.size = size;
        this.bun = bun;
        this.toppings = toppings;
    }// ends our Burger constructor

    // Getters
    public String getSize() {
        return size;
    }//ends our getSize

    public String getBun() {
        return bun;
    }//ends our getBun

    public String getToppings() {
        return toppings;
    }//ends our getToppings

    // Setters
    public void setSize(String size) {
        this.size = size;
    }//ends our setSize

    public void setBun(String bun) {
        this.bun = bun;
    }//ends our setBun

    public void setToppings(String toppings) {
        this.toppings = toppings;
    }//ends our setToppings

    // Override toString()
    @Override
    public void toString() {
        System.out.println("Type: Burger");
        System.out.println("Item: " + getItem());
        System.out.println("Price: $" + getPrice());
        System.out.println("Size: " + size);
        System.out.println("Bun: " + bun);
        System.out.println("Toppings: " + toppings);
    }//ends our toString
}

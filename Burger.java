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


    // Setters


    // Override toString()

}

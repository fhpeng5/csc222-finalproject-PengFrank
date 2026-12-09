public class Pizza extends MenuItem {
    // Pizza-specific fields. These fields are private.
    private String size;
    private String toppings;
    private String crust;

    // Full Pizza constructor.
    // Use super(item, price) to call the parent constructor.
    public Pizza(String item, double price, String size, String toppings, String crust) {
        super(item, price);

        this.size = size;
        this.toppings = toppings;
        this.crust = crust;
    }// ends our Pizza constructor

    // Getters


    // Setters


    // Override toString()

}

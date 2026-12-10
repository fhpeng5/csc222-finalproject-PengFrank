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
    public String getSize() {
        return size;
    }//ends our getSize

    public String getToppings() {
        return toppings;
    }//ends our getToppings

    public String getCrust() {
        return crust;
    }//ends our getCrust

    // Setters
    public void setSize(String size) {
        this.size = size;
    }//ends our setSize

    public void setToppings(String toppings) {
        this.toppings = toppings;
    }//ends our setToppings

    public void setCrust(String crust) {
        this.crust = crust;
    }//ends our setCrust

    // Override toString()
    @Override
    public void toString() {
        System.out.println("Type: Pizza");
        System.out.println("Item: " + getItem());
        System.out.println("Price: $" + getPrice());
        System.out.println("Size: " + size);
        System.out.println("Toppings: " + toppings);
        System.out.println("Crust: " + crust);
    }//ends our toString
}

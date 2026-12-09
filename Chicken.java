public class Chicken extends MenuItem {
    // Chicken-specific fields. These fields are private.
    private String crustType;
    private int pieces;

    // Full Chicken constructor.
    // Use super(item, price) to call the parent constructor.
    public Chicken(String item, double price, String crustType, int pieces) {
        super(item, price);

        this.crustType = crustType;
        this.pieces = pieces;
    }// ends our Chicken constructor

    // Getters


    // Setters


    // Override toString()

}

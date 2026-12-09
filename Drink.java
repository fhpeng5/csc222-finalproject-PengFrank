public class Drink extends MenuItem {
    // Drink-specific fields. These fields are private.
    private String size;
    private int calories;
    private boolean isCarbonated;
    private boolean isAlcoholic;

    // Full Drink constructor.
    // Use super(item, price) to call the parent constructor.
    public Drink(String item, double price, String size, int calories, boolean isCarbonated, boolean isAlcoholic) {
        super(item, price);

        this.size = size;
        this.calories = calories;
        this.isCarbonated = isCarbonated;
        this.isAlcoholic = isAlcoholic;
    }// ends our Drink constructor

    // Getters


    // Setters


    // Override toString()

}

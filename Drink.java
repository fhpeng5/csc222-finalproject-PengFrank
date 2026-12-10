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
    public String getSize() {
        return size;
    }//ends our getSize

    public int getCalories() {
        return calories;
    }//ends our getCalories

    public boolean getIsCarbonated() {
        return isCarbonated;
    }//ends our getIsCarbonated

    public boolean getIsAlcoholic() {
        return isAlcoholic;
    }//ends our getIsAlcoholic

    // Setters
    public void setSize(String size) {
        this.size = size;
    }//ends our setSize

    public void setCalories(int calories) {
        this.calories = calories;
    }//ends our setCalories

    public void setIsCarbonated(boolean isCarbonated) {
        this.isCarbonated = isCarbonated;
    }//ends our setIsCarbonated

    public void setIsAlcoholic(boolean isAlcoholic) {
        this.isAlcoholic = isAlcoholic;
    }//ends our setIsAlcoholic

    // Override toString()
    @Override
    public void toString() {
        System.out.println("Type: Drink");
        System.out.println("Item: " + getItem());
        System.out.println("Price: $" + getPrice());
        System.out.println("Size: " + size);
        System.out.println("Calories: " + calories);
        System.out.println("Carbonated (true/false): " + isCarbonated);
        System.out.println("Alcoholic (true/false): " + isAlcoholic);
    }//ends our toString
}

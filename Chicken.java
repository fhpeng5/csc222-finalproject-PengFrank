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
    public String getCrustType() {
        return crustType;
    }//ends out getCrustType

    public int getPieces() {
        return pieces;
    }//ends our getPieces

    // Setters
    public void setCrustType(String crustType) {
        this.crustType = crustType;
    }//ends our setCrustType

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }//ends our setPieces

    // Override toString()
    @Override
    public void toString() {
        System.out.println("Type: Chicken");
        System.out.println("Item: " + getItem());
        System.out.println("Price: $" + getPrice());
        System.out.println("Crust type: " + crustType);
        System.out.println("Pieces: " + pieces);
    }//ends our toString
}

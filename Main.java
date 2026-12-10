import java.util.ArrayList;
import java.util.Scanner;

// Driver class
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<MenuItem> menu = new ArrayList<>();

        // Numbered menu list
        int choice = 0;

        while (choice != 6) {
            System.out.println();
            System.out.println("===== Hokies Fast Food Menu =====");
            System.out.println("1. Add Burger");
            System.out.println("2. Add Pizza");
            System.out.println("3. Add Chicken");
            System.out.println("4. Add Drink");
            System.out.println("5. Display Menu");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            choice = Integer.parseInt(input.nextLine());

            if (choice == 1){
                System.out.println("Burger name: ");
                String item = input.nextLine();

                System.out.print("Price: ");
                double price = Double.parseDouble(input.nextLine());

                System.out.print("Size: ");
                String size = input.nextLine();

                System.out.print("Bun: ");
                String bun = input.nextLine();

                System.out.print("Toppings: ");
                String toppings = input.nextLine();

                Burger burger = new Burger(item, price, size, bun, toppings);

                menu.add(burger);

                System.out.println("Burger added.");
            }// ends if choice == 1

            else if (choice == 2){
                System.out.println("Pizza name: ");
                String item = input.nextLine();

                System.out.println("Price: ");
                double price = Double.parseDouble(input.nextLine());

                System.out.println("Size: ");
                String size = input.nextLine();

                System.out.println("Toppings: ");
                String toppings = input.nextLine();

                System.out.println("Crust type: ");
                String crust = input.nextLine();

                Pizza pizza = new Pizza(item, price, size, toppings, crust);

                menu.add(pizza);

                System.out.println("Pizza added.");
            }// ends else if choice == 2

            
        }// ends our while loop
    }// ends our main method/driver
}// ends our Main class

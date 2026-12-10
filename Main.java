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
                System.out.print("Burger name: ");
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
                System.out.print("Pizza name: ");
                String item = input.nextLine();

                System.out.print("Price: ");
                double price = Double.parseDouble(input.nextLine());

                System.out.print("Size: ");
                String size = input.nextLine();

                System.out.print("Toppings: ");
                String toppings = input.nextLine();

                System.out.print("Crust type: ");
                String crust = input.nextLine();

                Pizza pizza = new Pizza(item, price, size, toppings, crust);

                menu.add(pizza);

                System.out.println("Pizza added.");
            }// ends else if choice == 2

            else if (choice == 3){
                System.out.print("Chicken name: ");
                String item = input.nextLine();

                System.out.print("Price: ");
                double price = Double.parseDouble(input.nextLine());

                System.out.print("Crust type: ");
                String crustType = input.nextLine();

                System.out.print("Pieces: ");
                int pieces = Integer.parseInt(input.nextLine());

                Chicken chicken = new Chicken(item, price, crustType, pieces);

                menu.add(chicken);

                System.out.println("Chicken added.");
            }// ends else if choice == 3

            else if (choice == 4){
                System.out.print("Drink name: ");
                String item = input.nextLine();

                System.out.print("Price: ");
                double price = Double.parseDouble(input.nextLine());

                System.out.print("Size: ");
                String size = input.nextLine();

                System.out.print("Calories: ");
                int calories = Integer.parseInt(input.nextLine());

                System.out.print("Carbonated (true/false): ");
                boolean carbonated = Boolean.parseBoolean(input.nextLine());

                System.out.print("Alcoholic (true/false): ");
                boolean alcoholic = Boolean.parseBoolean(input.nextLine());

                Drink drink = new Drink(item, price, size, calories, carbonated, alcoholic);

                menu.add(drink);

                System.out.println("Drink added.");
            }// ends else if choice == 4

            else if (choice == 5){
                System.out.println();
                System.out.println("===== Menu Summary =====");

                for (MenuItem item : menu) {
                    item.toString();
                    System.out.println("-------------------");
                }// ends for loop
            }// ends else if choice == 5

            else if (choice == 6){
                System.out.println("Goodbye.");
            }// ends else if choice == 6

            else {
                System.out.println("Invalid choice. Please try again.");
            }// ends else statement
        }// ends our while loop

        input.close();
    }// ends our main method/driver
}// ends our Main class

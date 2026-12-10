import java.util.Scanner;

public class Modular_Programming {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        double currentSubTotal = 0.00;
        boolean stoppedShopping = false;

        System.out.println("Welcome to Vian's Store!");

        do {
            displayMenu();

            System.out.print("Select 1-5: ");
            int selection = input.nextInt();

            if (selection < 1 || selection > 5){
                System.out.println();
                System.out.println("Enter a valid Selection");
                System.out.println();
            } else {
                if (selection > 0 && selection < 5) {
                    System.out.print("How many would you like: ");
                    int quantity = input.nextInt();
                    System.out.println();
                    currentSubTotal += calculateSubTotal(getPrice(selection), quantity);
                } else {
                    stoppedShopping = true;
                    System.out.println();
                    System.out.println("Thank you for shopping!");
                }
            }
            System.out.println("Your current SubTotal is " + currentSubTotal);
            System.out.println();
        } while (!stoppedShopping);
        displayReceipt(currentSubTotal);
    }

    public static void displayMenu() {
        System.out.println("1. Pizza = $3.50");
        System.out.println("2. Hamburger = $5.00");
        System.out.println("3. Fries = $2.75");
        System.out.println("4. Water = $1.50");
    }

    public static double getPrice(int choice) {
        if (choice == 1) {
            return 3.50;
        } else if (choice == 2) {
            return 5.00;
        } else if (choice == 3) {
            return 2.75;
        } else if (choice == 4){
            return 1.50;
        } else {
            System.out.println("Invalid Input");
            return 0;
        }
    }

    public static double calculateSubTotal(double price, int quantity) {
        return price * quantity;
    }

    public static double calculateTax(double subTotal) {
        return Math.round((subTotal * 0.13) * 100.00) / 100.00;
    }

    public static void displayReceipt(double subtotal) {
        double FinalSubTotal = subtotal;
        double Tax = calculateTax(subtotal);
        double FinalTotal = FinalSubTotal + Tax;

        System.out.println("Your subtotal is " + FinalSubTotal);
        System.out.println("Tax added is " + Tax);
        System.out.println("Your Final Total is " + FinalTotal);
    }
}

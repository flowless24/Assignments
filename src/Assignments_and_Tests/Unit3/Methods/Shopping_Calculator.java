import java.util.Scanner;

public class Shopping_Calculator {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter the price: ");
        double cost = input.nextDouble();
        System.out.print("Enter the quantity: ");
        int amount = input.nextInt();

        double returned = calculateTotal(cost, amount);
        System.out.println("Total including Tax: " + returned);
    }

    public static double calculateTotal (double price, int quantity) {
         double total = price * quantity;
         double tax = total * 0.13;
         return Math.round((total + tax) * 100.00) / 100.00;
    }
}

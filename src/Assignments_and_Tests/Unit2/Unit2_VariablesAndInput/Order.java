

import java.util.Scanner;

public class Order {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int numBurgers, numFries, numSodas;
        double netTotal, tax, finalTotal;

        System.out.print("Enter the number of burgers: ");
        numBurgers = input.nextInt();

        System.out.print("Enter the number of fries: ");
        numFries = input.nextInt();

        System.out.print("Enter the number of sodas: ");
        numSodas = input.nextInt();

        netTotal = (numSodas * 0.99) + (numFries * 1.09) + (numBurgers * 1.69);
        tax = netTotal * 0.065;
        tax = Math.round(tax);
        finalTotal = netTotal + tax;

        System.out.println("Total before tax: $" + netTotal);
        System.out.println("Tax : $" + tax);
        System.out.printf("Final Total amount = $%.2f", finalTotal);
    }
}
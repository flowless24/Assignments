import java.util.Scanner;

public class Change {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int Cents, Quarters, Dimes, Nickles, Pennies;
        System.out.println("Enter amount change in cents: ");
        Cents = input.nextInt();

        Quarters = Cents / 25;
        Cents = Cents - (Quarters * 25);

        Dimes = Cents / 10;
        Cents = Cents - (Dimes * 10);

        Nickles = Cents / 5;
        Cents = Cents - (Nickles * 5);

        Pennies = Cents / 1;

        System.out.println("Quarters: " + Quarters);
        System.out.println("Dimes: " + Dimes);
        System.out.println("Nickles: " + Nickles);
        System.out.println("Pennies: " + Pennies);

    }
}

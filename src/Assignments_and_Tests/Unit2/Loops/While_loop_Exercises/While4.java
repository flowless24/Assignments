import java.util.Scanner;

public class While4 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int numsEntered = 0, subTotal = 0, currentNumber;
        double tax, finalTotal;

        do {
            System.out.print("Enter a value: ");
            currentNumber = input.nextInt();

            if (currentNumber != -1) {
                numsEntered += 1;
                subTotal = subTotal + currentNumber;
            };
            System.out.println("Your current SubTotal is: " + subTotal);
        } while (currentNumber != -1);

        tax = subTotal * 0.13;
        finalTotal = tax + subTotal;

        System.out.println("Number of Values Entered: " + numsEntered);
        System.out.println("Your current Total is: " + subTotal);
        System.out.printf("Your Tax is: %.2f%n", tax);
        System.out.printf("Your FinalTotal is: %.2f%n", finalTotal);


    }
}

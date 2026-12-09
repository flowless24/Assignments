import java.util.Scanner;

public class Repeat {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Variables
        int highestInt = Integer.MIN_VALUE, numNegative = 0, number;

        // A while loop for entering numbers
        do {
            System.out.print("Enter a number: ");
            number = input.nextInt();

            if (number < 0) {
                numNegative += 1;
            } else if (number > highestInt && number != 0) {
                highestInt = number;
            }
        } while (number != 0);

        // Display the highest int and the number of negative values
        System.out.println("Highest number " + highestInt);
        System.out.println("Number of negative values " + numNegative);
    }
}

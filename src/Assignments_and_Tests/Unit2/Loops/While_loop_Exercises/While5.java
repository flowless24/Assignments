import java.util.Scanner;

public class While5 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int num1 = (int) ((Math.random()) * 100);
        int num2 = (int) ((Math.random()) * 100);

        int attempts = 0;
        int correct = num1 + num2;
        int guess = 0;

        do {
            System.out.println("What is the total of " + num1 + " + " + num2);
            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts += 1;
        } while (guess != correct);

        System.out.println("It took you " + attempts + " attempts to get it correct!");
    }
}

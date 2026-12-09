import java.util.Scanner;

public class GuessingGame {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int randInt = (int) (Math.random() * 20) + 1, userGuess;
        System.out.print("Input a number from 1-20: ");
        userGuess = input.nextInt();

        System.out.println("Computer Guessed: " + randInt);
        if (userGuess == randInt) {
            System.out.println("You Guessed Correctly!");
        } else {
            System.out.println("Better Luck Next Time!");
        }
    }
}

import java.util.Scanner;

public class While1 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String username = "";
        int guesses = 0;

        System.out.print("Enter your username: ");
        username = input.nextLine();
        guesses += 1;

        while ((username.equalsIgnoreCase("john") || username.equalsIgnoreCase("vian")) == false) {
            System.out.println("You are not John");
            guesses += 1;
            System.out.print("Enter your username: ");
            username = input.nextLine();
        }

        System.out.println("Welcome");
        System.out.println("Times guessed: " + guesses);

    }
}

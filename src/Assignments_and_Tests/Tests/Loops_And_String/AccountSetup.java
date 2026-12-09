import java.util.Scanner;

public class AccountSetup {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Variables
        String username, password = "";

        // User saves their username
        System.out.print("Enter a username: ");
        username = input.next();

        // Makes sure the password is more than 6 letters
        do {
            System.out.print("Enter a password with at least 6 characters: ");
            password = input.next();
        } while (password.length() <= 5);

        // Makes username uppercase
        username = username.toUpperCase();

        // Displays the username and password
        System.out.println("Your username is " + username);
        System.out.println("Your password is " + password);
    }
}

import java.util.Scanner;

public class GamingAccount {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // variables
        String username = "", password = "";

        // username setup
        System.out.print("Enter your username: ");
        username = input.nextLine();

        // password setup + keeps asking for new password if is lower than 8 characters
        do {
            System.out.print("Enter a password more than 6 characters: ");
            password = input.nextLine();
        } while (password.length() < 6);

        // uppercase username and lowercase password
        username = username.toUpperCase();
        password = password.toLowerCase();

        // displays the username, password, and number of characters in the password to the user
        System.out.println("This is your username - " + username);
        System.out.println("This is your password - " + password);
        System.out.println("Number of characters in your password - " + password.length());
    }
}

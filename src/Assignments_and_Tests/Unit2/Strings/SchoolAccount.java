import java.util.Scanner;

public class SchoolAccount {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // variables
        String username = "", password = "";

        // username setup
        System.out.print("Enter your username: ");
        username = input.nextLine();

        // password setup + keeps asking for new password if is lower than 8 characters
        do {
            System.out.print("Enter a password more than 8 characters: ");
            password = input.nextLine();
        } while (password.length() < 8);

        // uppercase username and lowercase password
        username = username.toUpperCase();
        password = password.toLowerCase();

        // displays the username and password to the user
        System.out.println("This is your username - " + username);
        System.out.println("This is your password - " + password);
    }
}

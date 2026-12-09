import java.util.Scanner;

public class PasswordValidator {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String password = "";

        while (password.length() <= 5) {
            System.out.print("Enter a password: ");
            password = input.nextLine();
        }

        System.out.println("Password Accepted");
    }
}

import java.util.Scanner;

public class PasswordChecker {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String password;
        System.out.print("Enter your password: ");
        password = input.nextLine();

        if (password.length() >= 6) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }
    }
}

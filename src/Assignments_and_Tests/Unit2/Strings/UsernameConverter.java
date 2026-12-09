import java.util.Scanner;

public class UsernameConverter {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String username;
        System.out.print("Enter your name: ");
        username = input.nextLine();

        System.out.println(username.toUpperCase());
        System.out.println(username.toLowerCase());
    }
}

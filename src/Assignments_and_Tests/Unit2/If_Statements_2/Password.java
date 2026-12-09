import java.util.Scanner;

public class Password {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String userEntered;
        System.out.print("Enter the password: ");
        userEntered = input.nextLine();

        if (userEntered.equals("OpenSesame")) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Denied");
        }
    }
}

import java.util.Scanner;

public class NameLength {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String name;
        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.println("The number of letters in your name is: " + name.length());
    }
}

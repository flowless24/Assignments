import java.util.Scanner;

public class Personalized_Greeting {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter your name: ");
        String name = input.next();
        greet(name);
    }

    public static void greet(String personName) {
        System.out.println("Hello, " + personName);
    }
}

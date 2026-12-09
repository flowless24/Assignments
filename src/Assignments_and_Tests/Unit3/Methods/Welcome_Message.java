import java.util.Scanner;

public class Welcome_Message {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        welcome();
        welcome();
        welcome();
    }

    public static void welcome () {
        System.out.println("Welcome to Computer Science!");
        System.out.println("Let's learn about Java methods.");
    }
}

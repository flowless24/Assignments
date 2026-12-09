import java.util.Scanner;

public class EvenOdd {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int Number;
        System.out.print("Tell me a number: ");
        Number = input.nextInt();

        if (Number % 2 == 0) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
    }
}

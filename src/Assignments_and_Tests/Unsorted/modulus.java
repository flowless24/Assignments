import java.util.Scanner;

public class modulus {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int integer;
        int remainder;

        System.out.print("Tell me a number: ");
        integer = input.nextInt();

        remainder = integer % 3;

        if (remainder == 0) {
            System.out.println("The number is divisible by 3");
        } else {
            System.out.println("The number is NOT divisible by 3 and the remainder is " + remainder);
        }

    }
}
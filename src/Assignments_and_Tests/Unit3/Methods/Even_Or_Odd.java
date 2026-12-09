import java.util.Scanner;

public class Even_Or_Odd {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter a value: ");
        int value = input.nextInt();

        boolean isEven = isEven(value);
        if (!isEven) {
            System.out.println("The number is Not Even");
        } else {
            System.out.println("The number is Even");
        }
    }

    public static boolean isEven (int num) {
        int remainder = num % 2;
        // this works because 0 means true and 1 means false.
        return remainder == 0;
    }
}

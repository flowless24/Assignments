import java.util.Scanner;

public class While3 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int currentValue;
        int numsEntered = 0;
        int numsNegative = 0;
        int numsPositive = 0;

        do {
            System.out.print("Enter a integer: ");
            currentValue = input.nextInt();

            if (currentValue != 0) {
                numsEntered += 1;
                if (currentValue > 0) {
                    numsPositive += 1;
                } else {
                    numsNegative += 1;
                }
            }
        } while (currentValue != 0);
        System.out.println("Total numbers entered: " + numsEntered);
        System.out.println("Total Positive Numbers: " + numsPositive);
        System.out.println("Total Negative Numbers: " + numsNegative);
    }
}

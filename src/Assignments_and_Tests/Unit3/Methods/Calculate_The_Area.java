import java.util.Scanner;

public class Calculate_The_Area {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        double a, b;
        System.out.print("Enter the width: ");
        a = input.nextDouble();
        System.out.print("Enter the length: ");
        b = input.nextDouble();

        double result = rectangleArea(a, b);
        System.out.println("The result is " + result);
    }

    public static double rectangleArea(double valueA, double valueB) {
        return valueA * valueB;
    }
}

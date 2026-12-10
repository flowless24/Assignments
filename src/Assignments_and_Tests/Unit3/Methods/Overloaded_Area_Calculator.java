import java.util.Scanner;

public class Overloaded_Area_Calculator {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // calling the methods
        System.out.println("Area of the square = " + area(5));
        System.out.println("Area of the retangle = " + area(6.3, 5.6));;
        System.out.println("Area of the circle = " + area(5));;
    }

    // Calculating the area of a Square
    public static int area(int side) {
        int totalArea = side * side;
        // no rounding needed since it will always output an integer
        return totalArea;
    }

    // Calculating the area of a Retangle
    public static double area(double length, double width) {
        double totalArea = length * width;
        // rounding the return so we dont have to later
        return Math.round(totalArea * 100.00) / 100.00;
    }

    // Calculating the area of a Circle
    public static double area(double radius) {
        double totalArea = Math.PI * (Math.pow(radius, 2));
        // rounding the return so we dont have to later
        return Math.round(totalArea * 100.00) / 100.00;
    }
}

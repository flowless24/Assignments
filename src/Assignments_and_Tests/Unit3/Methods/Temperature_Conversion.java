import java.util.Scanner;

public class Temperature_Conversion {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter the celsius: ");
        int celsius = input.nextInt();

        double fahrenheit = toFahrenheit(celsius);
        System.out.println("The Fahrenheit temperature is " + fahrenheit);
    }

    public static double toFahrenheit (int temp) {
        return (double)temp * 9/5 + 32;
    }
}

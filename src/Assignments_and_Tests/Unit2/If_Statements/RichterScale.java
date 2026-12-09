import java.util.Scanner;

public class RichterScale {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        double magnitude;
        System.out.print("Enter the magnitude of the earthquake: ");
        magnitude = input.nextInt();

        if (magnitude < 2.0) {
            System.out.println("Micro");
        } else if (magnitude < 3.0) {
            System.out.println("Very Minor");
        } else if (magnitude < 4.0) {
            System.out.println("Minor");
        } else if (magnitude < 5.0) {
            System.out.println("Light");
        } else if (magnitude < 6.0) {
            System.out.println("Moderate");
        } else if (magnitude < 7.0) {
            System.out.println("Strong");
        } else if (magnitude < 8.0) {
            System.out.println("Major");
        } else if (magnitude < 10.0) {
            System.out.println("Great");
        } else {
            System.out.println("Meteoric");
        }
    }
}

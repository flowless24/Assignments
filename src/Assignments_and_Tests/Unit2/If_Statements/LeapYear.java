import java.util.Scanner;

public class LeapYear {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int year;
        System.out.print("Input a year to calculate: ");
        year = input.nextInt();

        if (year % 400 == 0) {
            System.out.println("This is a Leap year");
        } else if (year % 100 == 0) {
            System.out.println("This year is NOT a Leap year");
        } else if (year % 4 == 0) {
            System.out.println("This is a Leap year!");
        } else {
            System.out.println("This year is NOT a Leap year");
        }
    }
}

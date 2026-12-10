import java.util.Scanner;

public class Letter_Grade_Calculator {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter your mark: ");
        int currentMark = input.nextInt();

        if (currentMark >= 0 && currentMark <= 100) {
            System.out.println("You have an " + getGrade(currentMark));
        } else {
            System.out.println("Enter a valid input.");
        }

    }

    public static String getGrade(int mark) {
        if (mark < 50) {
            return "F";
        } else if (mark < 60) {
            return "D" ;
        } else if (mark < 70) {
            return "C";
        } else if (mark < 80) {
            return "B";
        } else {
            return "A";
        }
    }
}

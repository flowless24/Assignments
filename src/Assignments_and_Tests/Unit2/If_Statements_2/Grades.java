import java.util.Scanner;

public class Grades {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String letterGrade;
        System.out.print("Input your Letter Grade: ");
        letterGrade = input.nextLine();

        if (letterGrade.equalsIgnoreCase("A+") || letterGrade.equalsIgnoreCase("A")) {
            System.out.println("You have a 4.0 GPA!");
        } else if (letterGrade.equalsIgnoreCase("A-")) {
            System.out.println("You have a 3.7 GPA");
        } else if (letterGrade.equalsIgnoreCase("B+")) {
            System.out.println("You have a 3.3 GPA");
        } else if (letterGrade.equalsIgnoreCase("B")) {
            System.out.println("You have a 3.0 GPA");
        } else if (letterGrade.equalsIgnoreCase("B-")) {
            System.out.println("You have a 2.7 GPA");
        } else if (letterGrade.equalsIgnoreCase("C+")) {
            System.out.println("You have a 2.3 GPA");
        } else if (letterGrade.equalsIgnoreCase("C")) {
            System.out.println("You have a 2.0 GPA");
        } else if (letterGrade.equalsIgnoreCase("C-")) {
            System.out.println("You have a 1.7 GPA");
        } else if (letterGrade.equalsIgnoreCase("D+")) {
            System.out.println("You have a 1.3 GPA");
        } else if (letterGrade.equalsIgnoreCase("D")) {
            System.out.println("You have a 1.0 GPA");
        } else if (letterGrade.equalsIgnoreCase("F")) {
            System.out.println("You have a 0 GPA");
        } else {
            System.out.println("Please enter a valid input");
        }
    }
}

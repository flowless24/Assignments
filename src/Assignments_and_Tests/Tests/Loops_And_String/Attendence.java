import java.util.Scanner;

public class Attendence {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Variables
        String shortestName = "";
        int counter = 30, shortestString = Integer.MAX_VALUE;

        // While loop which lets you enter each students name, and counts if it has the shortest name or not.
        do {
            System.out.print("Enter a student's name: ");
            String student = input.next();

            if (student.length() < shortestString) {
                shortestName = student;
                shortestString = student.length();
            }
            counter -= 1;
        } while (counter >= 1);

        // Displays the name
        System.out.println("Shortest name is " + shortestName);
    }
}

import java.util.Scanner;

public class for5 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int numStudents;
        double currentStudentMark, total = 0, average;

        System.out.print("Enter number of students in the class: ");
        numStudents = input.nextInt();

        for (int i = 1; i <= numStudents; i++) {
            System.out.print("Enter student number " + i + " mark: ");
            currentStudentMark = input.nextDouble();
            total += currentStudentMark;
        }

        System.out.println("The class's Average is: " + (Math.round((total/(double)numStudents) * 100.0) / 100.0));
    }
}

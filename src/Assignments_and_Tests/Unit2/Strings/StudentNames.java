import java.util.Scanner;

public class StudentNames {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int numStudents = 0;
        boolean stopped = false;

        String studentName;
        while (!stopped) {
            System.out.print("Enter student name: ");
            studentName = input.nextLine();
            if (studentName.equalsIgnoreCase("stop")) {
                stopped = true;
            } else {
                stopped = false;
                numStudents += 1;
            }
        }

        System.out.println("Number of students named " + numStudents);
    }
}

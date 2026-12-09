import java.util.Scanner;

public class While2 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int NumStudents = 0;
        String studentName;
        boolean isDone = false;

        do {
            System.out.print("Enter student name: ");
            studentName = input.nextLine();
            if (!studentName.equalsIgnoreCase("done")) {
                NumStudents += 1;
            } else {
                isDone = true;
            }
        } while (!isDone);
        System.out.println("Counted all Students in the class!");
        System.out.println("Number of students is: " + NumStudents) ;
    }
}

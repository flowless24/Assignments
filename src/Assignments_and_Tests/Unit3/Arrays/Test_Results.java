import java.util.Scanner;

public class Test_Results {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int[] marks = new int[6];
        int lowestMark = Integer.MAX_VALUE;
        int numFailing = 0;


        System.out.println("Enter 6 of your test marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks for test " + (i+1) +": ");
            marks[i] = input.nextInt();
            input.nextLine();
        }

        System.out.print("Marks greater than 80:");
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 80){
                System.out.print(" " + marks[i]);
            }else if (marks[i] < 50) {
                numFailing += 1;
                if (marks[i] < lowestMark) {
                    lowestMark = marks[i];
                }
            }
        }
        System.out.println();

        System.out.println("Number of failing marks: " + numFailing);
        System.out.println("Lowest mark: " + lowestMark);
    }
}

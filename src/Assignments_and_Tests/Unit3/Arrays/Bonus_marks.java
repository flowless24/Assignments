import java.util.Scanner;

public class Bonus_marks {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // int array of marks
        int[] marks = {65, 82, 97, 74, 100};

        // loops through the marks
        System.out.print("Original Marks:");
        for (int i = 0; i < marks.length; i++){
            System.out.print(" " + marks[i]);
        }
        System.out.println();

        // calls the addBonus method
        addBonus(marks);

        // loops through the marks after the update
        System.out.print("Updated Marks:");
        for (int i = 0; i < marks.length; i++){
            System.out.print(" " + marks[i]);
        }
    }

    // Method that adds 5 marks to each index unless the index is more than or equals to 95 then it just turns it into 100.
    public static void addBonus(int[] grade){
        for (int i = 0; i < grade.length; i++) {
            if (grade[i] >= 95) {
                grade[i] = 100;
            } else {
                grade[i] += 5;
            }
        }
    }
}

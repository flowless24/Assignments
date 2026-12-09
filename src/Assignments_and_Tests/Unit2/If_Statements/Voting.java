import java.util.Scanner;

public class Voting {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int age;
        System.out.println("How old are you: ");
        age = input.nextInt();

        if (age >= 18) {
            System.out.println("You can vote!");
        } else {
            System.out.println("Not old enough to vote yet");
        }

    }
}

import java.util.Scanner;

public class PassOrFail {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int percentInClass;
        System.out.print("What mark did you get in his class: ");
        percentInClass = input.nextInt();

        if (percentInClass >= 50){
            System.out.println("Congratulations, you got the credit!");
        }
        else {
            System.out.println("You failed to obtain the credit...");
        }

    }
}
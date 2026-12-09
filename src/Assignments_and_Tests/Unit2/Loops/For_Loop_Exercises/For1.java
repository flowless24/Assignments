import java.util.Scanner;

public class For1 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int timesToLoop;
        String name;
        System.out.print("What is your name: ");
        name = input.nextLine();
        System.out.print("How many times do you want the output to loop: ");
        timesToLoop = input.nextInt();

        for (int i = 0 ; i < timesToLoop ; i++){
            System.out.println("Hello " + name);
        }
    }
}

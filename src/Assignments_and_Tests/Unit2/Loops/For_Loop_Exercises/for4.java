import java.util.Scanner;

public class for4 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String character;
        System.out.print("What character would you like to display: ");
        character = input.nextLine();

        for (int i = 1 ; i <= 10 ; i++) {
            System.out.print(i + " ");
            for (int j = 1  ; j <= i ; j++) {
                System.out.print(character);
            }
            System.out.println(" ");
        }
    }
}

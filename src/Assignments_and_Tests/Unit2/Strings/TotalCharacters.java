import java.util.Scanner;

public class TotalCharacters {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int totalCharacters = 0;
        boolean stopped = false;

        String word;
        while (!stopped) {
            System.out.print("Enter word: ");
            word = input.nextLine();
            if (word.equalsIgnoreCase("stop")) {
                stopped = true;
            } else {
                stopped = false;
                totalCharacters += word.length();
            }
        }

        System.out.println("Number of characters " + totalCharacters);
    }
}

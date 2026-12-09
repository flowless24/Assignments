import java.util.Scanner;

public class AverageWords {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int totalCharacters = 0, numWords = 0;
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
                numWords += 1;
            }
        }

        System.out.println("Average number of characters " + (Math.round(((double)totalCharacters / (double)numWords) * 100.0) / 100.0));
    }
}

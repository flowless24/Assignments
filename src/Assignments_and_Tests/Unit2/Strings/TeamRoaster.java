import java.util.Scanner;

public class TeamRoaster {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // varaibles
        int totalCharacters = 0, numWords = 0, numPlayers = 0;
        boolean stopped = false;
        String word;

        // while loop for continuous player names until the word "done" is said, also counts number of words, players, and total characters
        while (!stopped) {
            System.out.print("Enter Player Name: ");
            word = input.nextLine();
            if (word.equalsIgnoreCase("done")) {
                stopped = true;
            } else {
                stopped = false;
                totalCharacters += word.length();
                numWords += 1;
                numPlayers += 1;
            }
        }

        // displays the data collected
        System.out.println("Total Number of players = " + numPlayers);
        System.out.println("Total Number of characters = " + totalCharacters);
        System.out.println("Average Number of characters = " + (Math.round(((double)totalCharacters / (double)numWords) * 100.0) / 100.0));
    }
}

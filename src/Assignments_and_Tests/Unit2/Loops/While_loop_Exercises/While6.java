import java.util.Scanner;

public class While6 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int numPlayers, currentPlayer = 1;

        double average = 0;
        int highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE, highestPlayer = 0, lowestPlayer = 0, currentScore, totalScore = 0;

        System.out.print("Enter numbers of players: ");
        numPlayers = input.nextInt();

        do {
            System.out.print("How much did player " + currentPlayer + " score: ");
            currentScore = input.nextInt();
            totalScore += currentScore;
            if (currentScore > highest) {
                highest = currentScore;
                highestPlayer = currentPlayer;
            } else if (currentScore < lowest) {
                lowest = currentScore;
                lowestPlayer = currentPlayer;
            }

            currentPlayer += 1;
        } while (currentPlayer != (numPlayers + 1));
        average = (double) totalScore / numPlayers;
        System.out.printf("Average score is: %.2f%n", average);
        System.out.println("Player " + highestPlayer + " scored the most points which is " + highest);
        System.out.println("Player " + lowestPlayer + " scored the least points which is " + lowest);
    }
}

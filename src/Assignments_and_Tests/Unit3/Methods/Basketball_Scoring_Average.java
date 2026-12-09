import java.util.Scanner;

public class Basketball_Scoring_Average {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter the first player's score: ");
        int scoreA = input.nextInt();
        System.out.print("Enter the second player's score: ");
        int scoreB = input.nextInt();
        System.out.print("Enter the third player's score: ");
        int scoreC = input.nextInt();

        double average = calculateAverage(scoreA, scoreB, scoreC);
        System.out.println("The average of these values are " + average);
    }

    public static double calculateAverage(int score1, int score2, int score3){
        return Math.round(((double)(score1 + score2 + score3) / 3.0) * 100.00) / 100.00;
    }
}

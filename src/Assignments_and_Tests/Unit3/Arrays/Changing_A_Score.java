import java.util.Scanner;

public class Changing_A_Score {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int[] scores = {10, 20, 30, 40};

        System.out.println("Original score at index 1: " + scores[1]);

        System.out.println();
        System.out.println("Calling changeScore()");
        changeScore(scores[1]);
        System.out.println("Score in main: " + scores[1]);

        System.out.println();
        System.out.println("Calling changeArray()");
        changeArray(scores);
        System.out.println("Score in main: " + scores[1]);
    }

    // This only adds 10 to the score but doesn't actually save the value inside the array.
    public static void changeScore(int score){
        System.out.println("Score inside method: " + (score + 10));
    }

    // This changes the actual value by 10
    public static void changeArray(int[] score){
        score[1] += 10;
    }
}

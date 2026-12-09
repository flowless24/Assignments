import java.util.Scanner;

public class BoxScore {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Initializing the variables.
        String player1, player2, player3;
        int points1, points2, points3;

        // Saves player names and player points.
        System.out.print("Enter the name of the first player: ");
        player1 = input.nextLine();
        System.out.print("Enter the name of the second player: ");
        player2 = input.nextLine();
        System.out.print("Enter the name of the third player: ");
        player3 = input.nextLine();

        System.out.println("How many points did " + player1 + " score? ");
        points1 = input.nextInt();
        System.out.println("How many points did " + player2 + " score? ");
        points2 = input.nextInt();
        System.out.println("How many points did " + player3 + " score? ");
        points3 = input.nextInt();

        // Checks if all 3 have 10 or more points, or if 2 have 10 or more points, else lose
        if (points1 >= 10 && points2 >= 10 && points3 >= 10) {
            System.out.println("RAPTORS WIN!");
        } else if ((points1 >= 10 && points2 >= 10) || (points1 >= 10 && points3 >= 10) || (points2 >= 10 && points3 >= 10)) {
            System.out.println("RAPTORS WIN!");
        } else {
            System.out.println("Raptors lose...");
        }
    }
}

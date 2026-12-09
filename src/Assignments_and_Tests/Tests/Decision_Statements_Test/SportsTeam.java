import java.util.Scanner;

public class SportsTeam {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Initiates var teamPicked, user inputs team name and is saved inside that variable.
        String teamPicked;
        System.out.print("Enter A Canadian Team's Name: ");
        teamPicked = input.nextLine();

        // Compares teamPicked with 4 Major Toronto Teams, if it matches prints sport otherwise prints not a major team.
        if (teamPicked.equalsIgnoreCase("Maple leafs")) {
            System.out.println("That is a Hockey Team!");
        } else if (teamPicked.equalsIgnoreCase("Rock")) {
            System.out.println("That is a Lacrosse Team!");
        } else if (teamPicked.equalsIgnoreCase("Argos")) {
            System.out.println("That is a Football Team!");
        } else if (teamPicked.equalsIgnoreCase("Raptors")) {
            System.out.println("That is a Basketball Team!");
        } else {
            System.out.println("Not a major Toronto Sports Team");
        }
    }
}

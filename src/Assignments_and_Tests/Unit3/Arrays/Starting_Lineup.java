import java.util.Scanner;

public class Starting_Lineup {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[] players = {"Chloe", "Vian", "John", "Nathan", "Nkara"};

        System.out.println("The first player's name is " + players[0]);
        System.out.println("The fifth player's name is " + players[4]);

        players[2] = "Nike";
        System.out.println("The third player's name is " + players[2]);
        System.out.println("Number of players " + players.length);
    }
}

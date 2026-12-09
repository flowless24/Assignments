import java.util.Scanner;

public class Movies {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String genre;
        System.out.print("Enter a Genre: ");
        genre = input.nextLine();

        if (genre.equalsIgnoreCase("action")) {
            System.out.println("You might like 'mad max'");
        } else if (genre.equalsIgnoreCase("comedy")) {
            System.out.println("You might like 'Happy Gilmore'");
        } else if (genre.equalsIgnoreCase("drama")) {
            System.out.println("You might like 'The ShawShank Redemption");
        } else {
            System.out.println("Oops.. i've never heard of that one..");
        }
    }
}

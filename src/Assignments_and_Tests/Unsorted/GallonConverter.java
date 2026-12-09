import java.util.Scanner;

public class GallonConverter {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int NumGallons, NumQuarts, NumPints, NumCups, NumTeaspoons;

        System.out.print("Enter the number of Gallons you want to convert: ");
        NumGallons = input.nextInt();

        NumQuarts = NumGallons * 4;
        NumPints = NumQuarts * 2;
        NumCups = NumPints * 2;
        NumTeaspoons = NumCups * 16;

        System.out.println("in " + NumGallons + "there are =");
        System.out.println(NumQuarts + " Quarts");
        System.out.println(NumPints + " Pints");
        System.out.println(NumCups + " Cups");
        System.out.println(NumTeaspoons + " Teaspoons");


    }
}

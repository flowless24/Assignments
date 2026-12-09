import java.util.Scanner;

public class PackageCheck {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int Weight, Length, Width, Height, cubicCenti;

        System.out.print("Enter Weight In KG: ");
        Weight = input.nextInt();

        System.out.print("Enter Length in centimeters: ");
        Length = input.nextInt();
        System.out.print("Enter Width in centimeters: ");
        Width = input.nextInt();
        System.out.print("Enter Height in centimeters: ");
        Height = input.nextInt();

        cubicCenti = Length * Width * Height;

        if (Weight <= 27 && cubicCenti <= 100000) {
            System.out.println("Accepted!");
        } else if (Weight >= 27 && cubicCenti <= 100000) {
            System.out.println("Too heavy");
        } else if (Weight <= 27 && cubicCenti >= 100000) {
            System.out.println("Too Large");
        } else {
            System.out.println("Too Heavy and Too Large");
        }
    }
}

import java.util.Scanner;

public class NameShape {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int NumSides;
        System.out.print("Enter the number of sides your shape has from 3-10: ");
        NumSides = input.nextInt();

        if (NumSides == 3) {
            System.out.println("Your shape is a Triangle");
        } else if (NumSides == 4) {
            System.out.println("Your shape is a Square");
        } else if (NumSides == 5) {
            System.out.println("Your shape is a Pentagon");
        } else if (NumSides == 6) {
            System.out.println("Your shape is a Hexagon");
        } else if (NumSides == 7) {
            System.out.println("Your shape is a Heptagon");
        } else if (NumSides == 8) {
            System.out.println("Your shape is a Octagon");
        } else if (NumSides == 9) {
            System.out.println("Your shape is a Nonagon");
        } else if (NumSides == 10) {
            System.out.println("Your shape is a Decagon");
        } else {
            System.out.println("Please enter a number between 3-10");
        }
    }
}

import java.util.Scanner;

public class Triangle {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        double s1, s2, s3;

        System.out.print("Enter the length of Side 1: ");
        s1 = input.nextInt();
        System.out.print("Enter the length of Side 2: ");
        s2 = input.nextInt();
        System.out.print("Enter the length of Side 3: ");
        s3 = input.nextInt();

        if (s1 == s2 && s2 == s3) {
            System.out.println("This is an Equilateral Triangle");
        } else if (s1 == s2 || s1 == s3 || s2 == s3) {
            System.out.println("This is an Isosceles Triangle");
        } else {
            System.out.println("This is a Scalene Triangle");
        }


    }
}

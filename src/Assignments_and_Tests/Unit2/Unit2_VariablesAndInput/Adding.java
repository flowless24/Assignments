import java.util.Scanner;
public class Adding {
    static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
        int Num1;
        int Num2;
        int Total;

        System.out.print("Enter Value for Num1: ");
        Num1 = input.nextInt();
        System.out.print("Enter Value for Num2: ");
        Num2 = input.nextInt();
        
        Total = Num1 + Num2;
        
        System.out.println("Total is " + Total);

	}
}

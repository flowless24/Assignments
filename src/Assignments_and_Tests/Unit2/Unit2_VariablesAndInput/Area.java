

import java.util.Scanner;
public class Area {
    static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
        double Length;
        double Width;
        double Area;
        
        System.out.print("Enter Length in Meters: ");
        Length = input.nextDouble();
        System.out.print("Enter Width in Meters: ");
        Width = input.nextDouble();

        Area = Width * Length;
        
        System.out.println("Total Area in Meters = " + Area);

	}
}

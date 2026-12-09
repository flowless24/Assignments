

import java.util.Scanner;
public class Averages {
    static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
        double Mark1;
        double Mark2;
        double Mark3;
        double Mark4;
        double TotalAverage;
        
        System.out.print("Enter Mark for Subject1: ");
        Mark1 = input.nextDouble();
        System.out.print("Enter Mark for Subject2: ");
        Mark2 = input.nextDouble();
        System.out.print("Enter Mark for Subject3: ");
        Mark3 = input.nextDouble();
        System.out.print("Enter Mark for Subject4: ");
        Mark4 = input.nextDouble();
        
        TotalAverage = (Mark1 + Mark2 + Mark3 + Mark4) / 4;
        
        System.out.println("Total Average of all the Subjects " + TotalAverage);

	}
}



import java.util.Scanner;

public class BottleDeposit {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int smallContainers;
        int largeContainers;
        double refund;

        System.out.print("Enter the number of small containers: ");
        smallContainers = input.nextInt();

        System.out.print("Enter the number of large containers: ");
        largeContainers = input.nextInt();

        refund = (smallContainers * 0.10) + (largeContainers * 0.25);

        System.out.printf("Total refund amount: $%.2f", refund);
    }
}
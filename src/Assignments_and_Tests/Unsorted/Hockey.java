import java.util.Scanner;

public class Hockey {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int SnacksCost, DrinksCost, SticksCost, GogglesCost;

        System.out.println("Enter the amount of money spent on each of these items:");
        System.out.print("How much did you spend on Snacks: ");
        SnacksCost = input.nextInt();
        System.out.print("How much did you spend on Drinks: ");
        DrinksCost = input.nextInt();
        System.out.print("How much did you spend on Sticks: ");
        SticksCost = input.nextInt();
        System.out.print("How much did you spend on Goggles: ");
        GogglesCost = input.nextInt();

        int TotalCost = (SnacksCost + DrinksCost + SticksCost + GogglesCost);

        System.out.println("Category Budget");
        System.out.printf("Percentage of Money Spent on Snacks: %.2f%%%n", (((double)SnacksCost/TotalCost) * 100));
        System.out.printf("Percentage of Money Spent on Drinks: %.2f%%%n", (((double)DrinksCost/TotalCost) * 100));
        System.out.printf("Percentage of Money Spent on Sticks: %.2f%%%n", (((double)SticksCost/TotalCost) * 100));
        System.out.printf("Percentage of Money Spent on Goggles: %.2f%%%n", (((double)GogglesCost/TotalCost) * 100));

    }
}
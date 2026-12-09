

import java.util.Scanner;

public class Q2 {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int Subject1Hours, Subject2Hours, Subject3Hours, Subject4Hours;
        double Subject1percent, Subject2Percent, Subject3Percent, Subject4Percent;

        int TotalTime;

        System.out.print("Enter Amount of hours studying subject 1: ");
        Subject1Hours = input.nextInt();
        System.out.print("Enter Amount of hours studying subject 2: ");
        Subject2Hours = input.nextInt();
        System.out.print("Enter Amount of hours studying subject 3: ");
        Subject3Hours = input.nextInt();
        System.out.print("Enter Amount of hours studying subject 4: ");
        Subject4Hours = input.nextInt();

        TotalTime = Subject1Hours + Subject2Hours + Subject3Hours + Subject4Hours;

        Subject1percent = Math.round(((double) Subject1Hours / TotalTime) * 100);
        Subject2Percent = Math.round(((double) Subject2Hours / TotalTime) * 100);
        Subject3Percent = Math.round(((double) Subject3Hours / TotalTime) * 100);
        Subject4Percent = Math.round(((double) Subject4Hours / TotalTime) * 100);

        System.out.println("Percent of time spent studying Subject 1: " + Subject1percent);
        System.out.println("Percent of time spent studying Subject 2: " + Subject2Percent);
        System.out.println("Percent of time spent studying Subject 3: " + Subject3Percent);
        System.out.println("Percent of time spent studying Subject 4: " + Subject4Percent);


    }
}
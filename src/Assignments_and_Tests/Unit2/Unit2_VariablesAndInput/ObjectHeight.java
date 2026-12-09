

import java.util.Scanner;

public class ObjectHeight {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        double heightOutput;

        System.out.print("Enter a time less than 4.5 seconds: ");
        double currentTime = input.nextDouble();

        heightOutput = (100 - 4.9 * (Math.pow(currentTime, 2)));

        System.out.println("The current Height of the object is: " + heightOutput);

    }
}
import java.util.Scanner;

public class SoundLevels {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int dB;
        System.out.print("Enter the dB value: ");
        dB = input.nextInt();

        if (dB > 130) {
            System.out.println("Louder then a Jackhammer");
        } else if (dB == 130) {
            System.out.println("Jackhammer");
        } else if (dB > 106) {
            System.out.println("Between Jackhammer and Gas Lawnmower");
        } else if (dB == 106) {
            System.out.println("Gas Lawnmower");
        } else if (dB > 70) {
            System.out.println("Between Gas Lawnmower and Alarm Clock");
        } else if (dB == 70) {
            System.out.println("Alarm Clock");
        } else if (dB > 40) {
            System.out.println("Between Alarm Clock and Quiet Room");
        } else if (dB == 40) {
            System.out.println("Quiet Room");
        } else {
            System.out.println("Quieter then a Quiet Room");
        }
    }
}

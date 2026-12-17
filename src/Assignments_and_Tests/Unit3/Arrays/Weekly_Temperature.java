import java.util.Scanner;

public class Weekly_Temperature {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int[] temps = new int[7];

        for (int i = 0; i <= temps.length; i++){
            System.out.print("Enter a temperature: ");
            temps[i] = input.nextInt();
        }

        System.out.print("Temperatures in reverse order: ");
        for (int i = temps.length; i >= 0; i--){
            System.out.print(" " + temps[i]);
        }
    }
}

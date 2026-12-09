

import java.util.Scanner;

public class Conversion {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        int kiloM, meter, centiM, miliM;

        System.out.print("Enter length in Kilometers : ");
        kiloM = input.nextInt();

        meter = kiloM * 1000;
        centiM = meter * 100;
        miliM = centiM * 10;


        System.out.println("Length in Meters = " + meter);
        System.out.println("Length in Meters = " + centiM);
        System.out.println("Length in Meters = " + miliM);
    }
}
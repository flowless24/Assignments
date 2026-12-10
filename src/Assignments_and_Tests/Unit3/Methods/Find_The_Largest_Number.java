import java.util.Scanner;

public class Find_The_Largest_Number {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter the three numbers: ");
        int int1 = input.nextInt();
        int int2 = input.nextInt();
        int int3 = input.nextInt();

        System.out.println("The biggest number is " + largestNumber(int1, int2, int3));
    }

    public static int largestNumber (int num1, int num2, int num3) {
        if (num1 > num2 && num1 > num3) {
            return num1;
        } else if (num2 > num1 && num2 > num3) {
            return  num2;
        } else {
            return num3;
        }
    }
}

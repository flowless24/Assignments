import java.util.Scanner;

public class Count_The_Digits {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter a non Negative number: ");
        int Num = input.nextInt();

        System.out.println(Num + " has " + countDigits(Num) + " digits");
    }

    public static int countDigits(int number){
        if (number == 0) {
            return 1;
        }

        int remainder = number;
        int counter = 0;
        while (remainder > 0) {
            remainder /= 10;
            counter += 1;
        }
        return counter;
    }
}

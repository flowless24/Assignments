import java.util.Scanner;

public class Sum_Of_Integers {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter a positive number: ");
        int num = input.nextInt();
        if (num > 0){
            System.out.println("The sum is " + sumNumbers(num));
        } else {
            System.out.println("Enter a positive number");
        }
    }


    public static int sumNumbers (int endNum) {
        int total = 0;
        for (int i = 1; i <= endNum; i++){
            total += i;
        }
        return total;
    }
}

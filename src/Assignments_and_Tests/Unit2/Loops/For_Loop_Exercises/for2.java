import java.util.Scanner;

public class for2 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int num;
        System.out.print("What times tables would you like to know? : ");
        num = input.nextInt();

        for (int i = 1 ; i <= 12 ; i++){
            System.out.println(i + " x " + num + " = " + (i * num));
        }
    }
}

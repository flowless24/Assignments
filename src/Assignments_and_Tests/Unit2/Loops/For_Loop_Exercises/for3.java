import java.util.Scanner;

public class for3 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int numSymbols, numLines;
        String symbol;

        System.out.print("What symbol would you like to print: ");
        symbol = input.nextLine();
        System.out.print("How many symbols would you like to print: ");
        numSymbols = input.nextInt();
        System.out.print("How many lines would you like to print: ");
        numLines = input.nextInt();

        for (int i = 1 ; i <= numLines ; i++){
            for (int j = 1 ; j <= numSymbols ; j++) {
                System.out.print(symbol);
            };
            System.out.println(" ");
        }
    }
}

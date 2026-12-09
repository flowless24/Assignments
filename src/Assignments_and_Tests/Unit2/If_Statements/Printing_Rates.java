import java.util.Scanner;

public class Printing_Rates {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int NumCopies;
        double PricePerCopy, NetTotal, Tax, FinalTotal;

        System.out.print("Enter the number of copies you want: ");
        NumCopies = input.nextInt();

        if (NumCopies < 100) {
            PricePerCopy = 0.30;
        } else if (NumCopies < 500) {
            PricePerCopy = 0.28;
        } else if (NumCopies < 1000) {
            PricePerCopy = 0.26;
        } else {
            PricePerCopy = 0.25;
        }

        NetTotal = NumCopies * PricePerCopy;
        Tax = Math.round((NetTotal * 0.13) * 100.0) / 100.0;
        FinalTotal = Tax + NetTotal;

        System.out.println("Your NetTotal is " + NetTotal);
        System.out.println("Your Tax is " + Tax);
        System.out.println("Your Final Total is " + FinalTotal);

    }
}

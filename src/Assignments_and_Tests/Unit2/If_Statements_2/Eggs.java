import java.util.Scanner;

public class Eggs {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int Eggs, Dozen, ExtraEggs;
        double Total, PricePerEgg;

        System.out.print("How many Dozen would you like to purchase: ");
        Eggs = input.nextInt();

        Dozen = Eggs / 12;
        ExtraEggs = Eggs - (Dozen * 12);

        if (Dozen < 4) {
            PricePerEgg = 0.5;
        } else if (Dozen < 6) {
            PricePerEgg = 0.45;
        } else if (Dozen < 11) {
            PricePerEgg = 0.40;
        } else {
            PricePerEgg = 0.35;
        }

        Total = (Dozen * PricePerEgg) + (ExtraEggs * (PricePerEgg/12));
        System.out.printf("The bill equals to: $%.2f", Total);

    }
}

import java.util.Scanner;

public class Basketballs {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Initializing all variables, saving how many basketballs user wants to buy in variable basketballs.
        int basketBalls, costPerBall = 0;
        double finalTotal;
        System.out.print("How many Basketballs would you like: ");
        basketBalls = input.nextInt();

        // Checks if amount saved is more than 0, if it is then it checks how many depending on that it selects the price per ball.
        if (basketBalls > 0) {
            if (basketBalls < 30) {
                costPerBall = 30;
            } else if (basketBalls < 50) {
                costPerBall = 25;
            } else {
                costPerBall = 20;
            }
        }

        // Final calculations and prints
        System.out.println("Cost of each Basketball is " + costPerBall);
        finalTotal = costPerBall * basketBalls;
        finalTotal = (finalTotal + (finalTotal * 0.13));
        System.out.printf("Total cost is $%.2f", finalTotal);
    }
}

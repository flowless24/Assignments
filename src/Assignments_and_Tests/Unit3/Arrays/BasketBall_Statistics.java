import java.util.Scanner;

public class BasketBall_Statistics {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int highest = Integer.MIN_VALUE, total = 0;
        int[] points = {18, 24, 12, 30, 21};

        double average;

        for (int i = 0; i < points.length; i++){
            total += points[i];
            if (points[i] >= highest) {
                highest = points[i];
            }
        }

        average = Math.round(((double) total /points.length) * 100.00) / 100.00;

        System.out.println("Total points scored: " + total);
        System.out.println("Average points scored " + average);
        System.out.println("Highest points scored " + highest);
    }
}

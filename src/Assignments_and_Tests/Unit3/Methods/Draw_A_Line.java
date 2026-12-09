import java.util.Scanner;

public class Draw_A_Line {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        drawLine(5);
        drawLine(10);
        drawLine(3);
    }

    public static void drawLine(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}

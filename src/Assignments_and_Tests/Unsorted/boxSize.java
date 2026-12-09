import java.util.Scanner;

public class boxSize {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int width, height, length;

        System.out.print("Input Width: ");
        width = input.nextInt();
        System.out.print("Input Height: ");
        height = input.nextInt();
        System.out.print("Input Length: ");
        length = input.nextInt();

        if (width <= 10 && height <= 10 && length <= 10){
            System.out.println("Accepted!");
        } else {
            System.out.println("Reject");
        }
    }
}

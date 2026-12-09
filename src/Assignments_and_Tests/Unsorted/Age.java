import java.util.Scanner;

public class Age {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int age;
        System.out.print("What is your age? : ");
        age = input.nextInt();
        if (age > 18) {
            System.out.println("You are an Adult");
        } else if (age > 12) {
            System.out.println("You are a teenager");
        } else if (age > 10) {
            System.out.println("You are a preteen");
        } else if (age > 5) {
            System.out.println("You are a child");
        } else {
            System.out.println("You are a toddler");
        }
    }
}
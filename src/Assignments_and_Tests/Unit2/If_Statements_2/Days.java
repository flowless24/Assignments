import java.util.Scanner;

public class Days {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String Day;
        System.out.print("Enter a day of the week: ");
        Day = input.nextLine();

        if (Day.equalsIgnoreCase("Monday") || Day.equalsIgnoreCase("Friday")) {
            System.out.println("Almost the Weekend!");
        } else if (Day.equalsIgnoreCase("Saturday") || Day.equalsIgnoreCase("Sunday")) {
            System.out.println("Enjoy your weekend!");
        } else {
            System.out.println("Work Hard!");
        }
    }
}

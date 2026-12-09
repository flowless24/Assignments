

import java.util.Scanner;
public class Hello {
    static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
	    String Name;
	    System.out.print("Enter Name: ");
	    Name = input.nextLine();
	    System.out.println("Hello, " + Name);
	    
	}
}

import java.util.Scanner;

public class MethodsArrays {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // arrays used to test.
        int[] numList = {4, 6, 8, 23, 435, 693, 213, 23, 4, 5};
        String[] wordList = {"Vian", "Word", "Apple", "Banana", "Volcano", "Hey"};

        // checkScholarship
        // lower than 5
        System.out.println("Is 6 more than 5: " + checkScholarship(6));
        // greater than 5
        System.out.println("Is 4 more than 5: " + checkScholarship(4));
        System.out.println();

        // highestValue
        // returns the highest number
        System.out.println("The highest number in the numList array is: " + highestValue(numList));
        System.out.println();

        // low
        // checks how many numbers in numList is less than 50.
        System.out.println("How many numbers in numList is less than 50: " + low(numList));
        System.out.println();

        // leastCharacters
        // checks which word has the least characters in the list
        System.out.println("What word has the least amount of characters in wordList: " + leastCharacters(wordList));
        System.out.println();
    }

    // main has test's check GitHub for full code!
    public static boolean checkScholarship(int input){
        // if statement which checks if the input is more than or equals to 5
        if (input >= 5){
            return true;
        } else {
            return false;
        }
    }

    public static int highestValue(int[] input){
        int highest = Integer.MIN_VALUE;

        // goes through the whole list and checks if it is the biggest number recorded so far
        for (int i = 0; i < input.length; i++){
            if (input[i] > highest) {
                highest = input[i];
            }
        }
        // returns the highest value saved
        return highest;
    }

    public static int low(int[] input) {
        int numMoreThan50 = 0;

        // goes through the whole list and checks which numbers are less than 50
        for (int i = 0; i < input.length; i++){
            if (input[i] < 50) {
                numMoreThan50 += 1;
            }
        }

        // returns the num saved
        return numMoreThan50;
    }

    public static String leastCharacters(String[] input){
        String leastChar = "";
        int NumChar = Integer.MAX_VALUE;

        // goes through the list, checks the length to numChar, if true then it replaces the saved with the new one.
        for (int i = 0; i < input.length; i++) {
            if (input[i].length() < NumChar){
                NumChar = input[i].length();
                leastChar = input[i];
            }
        }

        // returns the word
        return leastChar;
    }
}

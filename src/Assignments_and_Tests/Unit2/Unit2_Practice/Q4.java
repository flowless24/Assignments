

import java.util.Scanner;

public class Q4 {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int secondsStudyied, minutesStudyied, hourStudyied;

        System.out.print("How many seconds have you being studying for : ");
        secondsStudyied = input.nextInt();

        hourStudyied = secondsStudyied / 3600;
        secondsStudyied = secondsStudyied - (hourStudyied * 3600);
        minutesStudyied = secondsStudyied / 60;
        secondsStudyied = secondsStudyied - (minutesStudyied * 60);

        System.out.println("Hours studyied = " + hourStudyied);
        System.out.println("minutes studyied = " + minutesStudyied);
        System.out.println("seconds studyied = " + secondsStudyied);

    }
}
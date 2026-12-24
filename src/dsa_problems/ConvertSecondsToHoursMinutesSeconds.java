package dsa_problems;


import java.util.Scanner;

public class ConvertSecondsToHoursMinutesSeconds {

    static int calculateHours(int totalSeconds) {
        return totalSeconds / 3600;
    }

    static int calculateRemainingSeconds(int totalSeconds) {
        return totalSeconds % 3600;
    }

    static int calculateMinutes(int remainingSeconds) {
        return remainingSeconds / 60;
    }

    static int calculateSeconds(int remainingSeconds) {
        return remainingSeconds % 60;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total seconds: ");
        int totalSeconds = sc.nextInt();

        int hours = calculateHours(totalSeconds);

        int remainingSeconds =
                calculateRemainingSeconds(totalSeconds);

        int minutes = calculateMinutes(remainingSeconds);

        int seconds = calculateSeconds(remainingSeconds);

        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + seconds);

        sc.close();
    }
}


package dsa_problems;

import java.util.Scanner;

public class CalculateTotalAveragePercentage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter English marks: ");
        int english = sc.nextInt();

        System.out.print("Enter Mathematics marks: ");
        int mathematics = sc.nextInt();

        System.out.print("Enter Science marks: ");
        int science = sc.nextInt();

        System.out.print("Enter Computer marks: ");
        int computer = sc.nextInt();

        System.out.print("Enter Physics marks: ");
        int physics = sc.nextInt();

        int total = english + mathematics + science + computer + physics;

        double average = total / 5.0;

        double percentage = (total / 500.0) * 100;

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}

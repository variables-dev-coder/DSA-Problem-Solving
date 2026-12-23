package dsa_problems;

import java.util.Scanner;

public class CalculateTotalAveragePercentage2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Language mark : ");
        int firstLanguage = sc.nextInt();

        System.out.print("Enter Second Language mark : ");
        int secondLanguage = sc.nextInt();

        System.out.print("Enter Mathematics mark : ");
        int mathematics = sc.nextInt();

        System.out.print("Enter Chemistry mark : ");
        int chemistry = sc.nextInt();

        System.out.print("Enter Physics mark : ");
        int physics = sc.nextInt();

        double total = firstLanguage + secondLanguage + mathematics + chemistry + physics;

        double average = total / 5.0;

        double percentage = (total / 500.0) * 100;

        System.out.println("Total of 5 subject marks is = " + total);

        System.out.println("Average marks of 5 subject is = " + average);

        System.out.println("Percentage of 5 subject is = " + percentage + " % ");
    }
}

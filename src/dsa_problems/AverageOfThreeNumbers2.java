package dsa_problems;

import java.util.Scanner;

public class AverageOfThreeNumbers2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter Second Number : ");
        double number2 = sc.nextDouble();

        System.out.print("Enter Third Number : ");
        double number3 = sc.nextDouble();

        double sum = number1 + number2 + number3;

        double average = sum / 3.0;

        System.out.println("Average of total three numbers is : " + average);
    }
}

package javaBasicsFundamentals;

import java.util.Scanner;

public class SumOfDigits_UserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int number = sc.nextInt();

        int sum = 0;

        while (number > 0) {

            int digit = number % 10;   // searching last number

            sum = digit + sum;    // add last number with sum

            number = number / 10;  // remove last number

        }

        System.out.println(sum);

        sc.close();
    }
}

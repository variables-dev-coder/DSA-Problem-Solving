package javaBasicsFundamentals;

import java.util.Scanner;

public class Remainder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1 : ");
        int number1 = sc.nextInt();

        System.out.print("Enter number2 : ");
        int number2 = sc.nextInt();

        if (number2 != 0) {

            int reminder = number1 % number2;

            System.out.println("Reminder is : " + reminder);

        } else {

            System.out.println("Cannot calculate remainder with zero divisor.");
        }

        sc.close();
    }
}

package javaBasicsFundamentals;

import java.util.Scanner;

public class DivideTwoNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter second number : ");
        double number2 = sc.nextDouble();

        if (number2 != 0) {

            double divide = number1 / number2;

            System.out.println("Division result is : " + divide);

        } else if (number2 == 0) {

            System.out.println("Invalid number, check input value");
        }

        sc.close();
    }
}

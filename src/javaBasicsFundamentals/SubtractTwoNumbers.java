package javaBasicsFundamentals;

import java.util.Scanner;

public class SubtractTwoNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1 : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter number2 : ");
        double number2 = sc.nextDouble();

        double subtract = number1 - number2;

        System.out.println("Subtract of Two numbers is : " + subtract);

        sc.close();
    }
}

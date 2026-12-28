package javaBasicsFundamentals;

import java.util.Scanner;

public class MultiplyTwoNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number1 : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter Number2 : ");
        double number2 = sc.nextDouble();

        double multiply = number1 * number2;

        System.out.println("Multiplication of Two numbers is : " + multiply);

        sc.close();
    }
}

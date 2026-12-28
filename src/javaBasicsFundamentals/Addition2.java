package javaBasicsFundamentals;

import java.util.Scanner;

public class Addition2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1 : ");
        double number1 = sc.nextDouble();

        System.out.print("Enter number2 : ");
        double number2 = sc.nextDouble();

        double addition = number1 + number2;

        System.out.println("Addition of Two Number is : " + addition);

        sc.close();
    }
}

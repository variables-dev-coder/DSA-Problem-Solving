package javaBasicsFundamentals;

import java.util.Scanner;

public class CalculateSimpleInterest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal : ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Interest rate : ");
        double rate = sc.nextDouble();

        System.out.print("Enter Total Years : ");
        double years = sc.nextDouble();

        double simpleInterest = (principal * rate * years) / 100;

        double totalAmount = simpleInterest + principal;

        System.out.println("Simple interest is : " + simpleInterest);

        System.out.println("Total Amount is : " + totalAmount);

        sc.close();
    }
}

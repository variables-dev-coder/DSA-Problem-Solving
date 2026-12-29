package javaBasicsFundamentals;

import java.util.Scanner;

public class CompoundInterest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount : ");
        double principal = sc.nextDouble();

        System.out.print("Enter interest rate : ");
        double interestRate = sc.nextDouble();

        System.out.print("Enter time in years : ");
        double time = sc.nextDouble();

        double amount = principal * Math.pow(1 + interestRate / 100, time);

        double compoundInterest = amount - principal;

        System.out.println("Total amount : " + amount);

        System.out.println("Compound Interest : " + compoundInterest);

        sc.close();
    }
}

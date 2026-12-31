package javaBasicsFundamentals;

import java.util.Scanner;

public class AverageOfThreeNumbers2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number1 = ");
        double number1 = sc.nextDouble();

        System.out.print("Enter Number2 = ");
        double number2 = sc.nextDouble();

        System.out.print("Enter Number3 = ");
        double number3 = sc.nextDouble();

        double sumOfThreeNumbers = number1 + number2 + number3;

        double averageOfThreeNumbers = sumOfThreeNumbers / 3.0;

        System.out.println("Average of Three Numbers is = " + averageOfThreeNumbers);
    }
}

package javaBasicsFundamentals;

import java.util.Scanner;

public class CelsiusToFahrenheit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Celsius Temperature : ");
        double celsius = sc.nextDouble();

        double convertFahrenheit = (9.0 / 5.0) * celsius + 32;

        System.out.println("Celsius to Fahrenheit temperature is : " + convertFahrenheit);

        sc.close();
    }
}

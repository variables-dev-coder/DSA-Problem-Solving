package javaBasicsFundamentals;

import java.util.Scanner;

public class ConvertFahrenheitCelsius {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit Temperature : ");
        double fahrenheit = sc.nextDouble();

        double convertFahrenheitCelsius = 5.0 / 9.0 * (fahrenheit - 32);

        System.out.println("Fahrenheit Temperature is : " + convertFahrenheitCelsius);

        sc.close();
    }
}

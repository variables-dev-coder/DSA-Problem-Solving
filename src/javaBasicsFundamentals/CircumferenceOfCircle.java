package javaBasicsFundamentals;

import java.util.Scanner;

public class CircumferenceOfCircle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Circle Radius : ");
        double radius = sc.nextDouble();

        double circumference = 2 * Math.PI * radius;

        System.out.println("Circumference of circle is = " + circumference);

        sc.close();
    }
}

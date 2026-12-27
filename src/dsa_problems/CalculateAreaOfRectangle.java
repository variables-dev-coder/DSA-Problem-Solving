package dsa_problems;

import java.util.Scanner;

public class CalculateAreaOfRectangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of Rectangle : ");
        double length = sc.nextDouble();

        System.out.print("Enter Width of Rectangle : ");
        double width = sc.nextDouble();

        double area = length * width;

        System.out.println("Area of Rectangle is : " + area);
    }
}

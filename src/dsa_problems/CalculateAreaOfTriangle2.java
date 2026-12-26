package dsa_problems;

import java.util.Scanner;

public class CalculateAreaOfTriangle2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base : ");
        double base = sc.nextDouble();

        System.out.print("Enter the height : ");
        double height = sc.nextDouble();

        double area = (base * height) / 2;

        System.out.print("Area of the triangle : " + area);
    }
}

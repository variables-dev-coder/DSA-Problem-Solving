package javaBasicsFundamentals;


import java.util.Scanner;

public class SquareAndCube {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        double number = sc.nextDouble();

        double square = number * number;

        double cube = number * number * number;

        System.out.println("Square of number: " + square);
        System.out.println("Cube of number: " + cube);

        sc.close();
    }
}


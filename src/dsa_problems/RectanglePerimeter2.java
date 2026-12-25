package dsa_problems;

import java.util.Scanner;

public class RectanglePerimeter2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length : ");
        int length = sc.nextInt();

        System.out.print("Enter Width : ");
        int width = sc.nextInt();

        double perimeter = 2 * (length + width);

        System.out.println("Perimeter of rectangle : " + perimeter);
    }
}

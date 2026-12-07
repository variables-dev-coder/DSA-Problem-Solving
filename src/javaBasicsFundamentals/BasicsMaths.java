package javaBasicsFundamentals;

public class BasicsMaths {

    public static void main(String[] args) {

        // Type Casting - one data type to another data type

        int a = 10;

        double b = a;

        System.out.println(b);  // 10.0

        System.out.println("Widening Casting (Automatic)");

        int number = 20;
        double result = number;
        System.out.println(result); // 20.0

        System.out.println("Narrowing Casting (Manual)");

        double dvalue = 17.5;
        int r1 = (int) dvalue;
        System.out.println(r1);
        
    }
}

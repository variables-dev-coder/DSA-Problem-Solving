package javaBasicsFundamentals;

public class LogicalOR {

    public static void main(String[] args) {

        int age = 60;
        boolean membership = false;

        boolean discount = age >= 60 || membership;

        System.out.println(discount);
    }
}

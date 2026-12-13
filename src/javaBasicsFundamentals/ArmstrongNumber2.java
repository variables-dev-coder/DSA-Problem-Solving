package javaBasicsFundamentals;

public class ArmstrongNumber2 {

    public static void main(String[] args) {

        int number = 153;

        int original = number;
        int temp = number;

        int count = 0;
        int sum = 0;

        // Step 1: Count digits
        while (temp > 0) {

            count++;

            temp = temp / 10;
        }

        // Step 2: Calculate sum of powers
        while (number > 0) {

            int digit = number % 10;

            sum = sum + (int) Math.pow(digit, count);

            number = number / 10;
        }

        // Step 3: Compare
        if (original == sum) {

            System.out.println("Armstrong Number");

        } else {

            System.out.println("Not Armstrong Number");
        }
    }
}

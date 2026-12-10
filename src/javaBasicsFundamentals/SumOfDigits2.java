package javaBasicsFundamentals;

public class SumOfDigits2 {

    public static void main(String[] args) {

        int number = 364346;
        int sum = 0;

        while (number > 0) {

            int digit = number % 10; // searching last number

            sum = sum + digit;  // add last number with sum like sum + 6

            number = number / 10; // remove last number

        }

        System.out.println(sum);
    }
}

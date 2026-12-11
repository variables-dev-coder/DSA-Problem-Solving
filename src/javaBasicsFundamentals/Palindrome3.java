package javaBasicsFundamentals;

public class Palindrome3 {
    public static void main(String[] args) {
        int number = 1221;
        int original = number;
        int reverse = 0;

        while (number > 0) {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;
        } if (original == number) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}

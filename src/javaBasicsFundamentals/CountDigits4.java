package javaBasicsFundamentals;

public class CountDigits4 {

    public static void main(String[] args) {

        int digits = 987;
        int count = 0;

        while (digits > 0) {

            digits = digits / 10;
             count++;
        }

        System.out.println(count);
    }
}

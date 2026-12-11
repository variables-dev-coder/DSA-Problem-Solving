package javaBasicsFundamentals;

public class CountDigit6 {
    public static void main(String[] args) {

        int number = 1245678;
        int count = 0;

        while (number > 0) {

            number = number / 10;
            count++;
        }

        System.out.println(count);
    }
}

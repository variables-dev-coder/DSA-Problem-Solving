package javaBasicsFundamentals;

public class CountDigits2 {

    public static void main(String[] args) {

        int number = 345678;
        int count = 0;

        if (number == 0) {
            count = 1;
        } else {
            while (number > 0) {

                number = number / 10;
                count++;

            }

            System.out.println("Total Digits : " + count);
        }
    }
}

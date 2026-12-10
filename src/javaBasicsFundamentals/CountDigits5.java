package javaBasicsFundamentals;

public class CountDigits5 {

    public static void main(String[] args) {

        int num = 0;
        int count = 0;

        while (num > 0) {
            num = num / 10;
            count++;
        }

        System.out.println(count);
    }
}

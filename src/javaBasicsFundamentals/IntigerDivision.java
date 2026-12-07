package javaBasicsFundamentals;

public class IntigerDivision {
    public static void main(String[] args) {
        int a = 100;
        int b = 23;

        int result = a / b;

        System.out.println("Division is : " + result); // 4

        // But Here i want double value
        double result2 = (double) a / b;
        System.out.println("integer to double value : " + result2);

        System.out.println("==================");

        double x = 100;
        double y = 23;

        double xy = x / y;

        System.out.println("Double value division value is : " + xy); // 4.3478260869565215
    }
}

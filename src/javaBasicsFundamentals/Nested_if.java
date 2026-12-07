package javaBasicsFundamentals;

public class Nested_if {

    public static void main(String[] args) {

        boolean isRegister = true;
        boolean feesPaid = true;

        if (isRegister) {

            if (feesPaid) {
                System.out.println("allowed to exam");
            }
        }
    }
}

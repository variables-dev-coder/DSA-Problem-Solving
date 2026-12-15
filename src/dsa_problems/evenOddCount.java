package dsa_problems;

public class evenOddCount {

    public static int[] evenOddCount(int[] arr) {

        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        return new int[]{evenCount, oddCount};
    }

    public static void main(String[] args) {

        int[] arr = {10, 21, 34, 12, 45, 20, 56, 10, 40, 30};

        int[] result = evenOddCount(arr);

        System.out.println("Even numbers : " + result[0]);
        System.out.println("Odd numbers : " + result[0]);
    }
}

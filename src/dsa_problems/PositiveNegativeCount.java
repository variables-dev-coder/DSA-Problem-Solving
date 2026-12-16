package dsa_problems;

public class PositiveNegativeCount {

    public static int[] positiveNegativeCount(int[] arr) {

        int positiveCount = 0;
        int negativeCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {

                positiveCount++;

            } else if (arr[i] < 0) {

                negativeCount++;

            }
        }

        return new int[] {positiveCount, negativeCount};
    }

    public static void main(String[] args) {

        int[] arr = {10, -5, 20, -15, 0, 30, -8};

        int[] result = positiveNegativeCount(arr);

        System.out.println("Positive Number is :" + result[0]);

        System.out.println("Negative Number is :" + result[1]);
    }
}

package dsa_problems;

public class FindMaximumElement {

    public static int findMaximum(int[] arr) {

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {

                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {

        int[] arr = {50, 40, 10, 40, 20, 5};

        System.out.println(findMaximum(arr));
    }
}

package dsa_problems;

public class FindMaximum_Main {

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

        int[] arr = {5, 8, 1, 4, 9, 15, 20};

        System.out.println(findMaximum(arr));
    }
}

package dsa_problems;

public class FindMinimum_element {

    public static int findMinimumElement(int[] arr) {

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {

                min = arr[i];
            }
        }

        return min;
    }

    public static void main(String[] args) {

        int[] arr = {-30, -40, - 100, -10, -20};

        System.out.println(findMinimumElement(arr));
    }
}

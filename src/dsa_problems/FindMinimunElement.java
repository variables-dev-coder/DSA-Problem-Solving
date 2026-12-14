package dsa_problems;

public class FindMinimunElement {

    public static int findMinmumElement(int[] arr) {

        int small = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < small) {

                small = arr[i];
            }
        }

        return small;
    }

    public static void main(String[] args) {

        int[] arr = {3, 5, 1, 8, 4};

        System.out.println(findMinmumElement(arr));
    }
}

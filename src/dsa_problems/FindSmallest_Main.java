package dsa_problems;

public class FindSmallest_Main {

    public static int findSmallest(int[] arr) {

        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < smallest) {

                smallest = arr[i];
            }
        }

        return smallest;
    }

    public static void main(String[] args) {

        int[] arr = {20, 15, 25, 8, 10};

        System.out.println(findSmallest(arr));

    }
}

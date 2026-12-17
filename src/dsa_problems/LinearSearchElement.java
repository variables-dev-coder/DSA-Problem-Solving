package dsa_problems;

public class LinearSearchElement {

    public static int linearSearchElement(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 4, 6, 20, 45, 30, 1, 6};

        int target = 30;

        int result = linearSearchElement(arr, target);

        if (result != -1) {
            System.out.println("Element found at index : " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}

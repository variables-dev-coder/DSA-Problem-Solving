package dsa_problems;

public class Divisible {

    public static int divisible(int[] arr) {

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 3 == 0 && arr[i] % 5 == 0 ) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {15, 10, 30, 9, 45, 20, 60, 7};

        System.out.println("Count is : " + divisible(arr));
    }
}

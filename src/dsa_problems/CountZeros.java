package dsa_problems;

public class CountZeros {

    public static int zeroCount(int[] arr) {

        int zerosCount = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                zerosCount++;
            }
        }

        return zerosCount;
    }

    public static void main(String[] args) {

        int[] arr = {0, 10, 0, 20, 30, 0, 40};

        System.out.println("Total Zeros : " + zeroCount(arr));
    }
}

package dsa_problems;

public class SecondLargestElement {

    public static void main(String[] args) {

        int[] arr = {10, 25, 30, 45, 50, 35};

        int largest = arr[0];
        int secondLargest = 0;

        boolean foundSecond = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {

                secondLargest = largest;
                largest = arr[i];

                foundSecond = true;

            } else if (arr[i] < largest && (!foundSecond || arr[i] > secondLargest)) {

                secondLargest = arr[i];
                foundSecond = true;

            }
        } if (foundSecond) {
            System.out.println("Second Largest : " + secondLargest);
        } else {
            System.out.println("Second Largest does not exit");
        }
    }
}

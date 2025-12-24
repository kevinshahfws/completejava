package Array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
//        int[] inputArray = {20, 35, -15, 7, 55, 1, -22};
        int[] inputArray = {1, 2, 3, 4};
        System.out.println(Arrays.toString(reverseArray(inputArray)));
    }

    private static int[] reverseArray(int[] inputArray) {
        int[] reversedArray = new int[inputArray.length];
        int reversePosition = 0;
        for(int i = inputArray.length - 1; i>=0; i--) {
            reversedArray[reversePosition] = inputArray[i];
            reversePosition++;
        }
        return reversedArray;
    }
}

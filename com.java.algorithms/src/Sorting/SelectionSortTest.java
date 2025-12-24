package Sorting;

import java.util.Arrays;

public class SelectionSortTest {
    public static void main(String[] args) {
        int[] inputArray = {20, 35, -15, 7, 55, 1, -22};

        for(int i=0; i<inputArray.length-1; i++) {
            for(int j = i; j<inputArray.length; j++) {
                int minimum = i;
                if(inputArray[j] < inputArray[minimum]) {
                    minimum = j;
                    swap(inputArray, minimum, i);
                }
            }
        }
        System.out.println(Arrays.toString(inputArray));
    }

    private static void swap(int[] arrayToSort, int i, int j) {
        if(i == j) {
            return;
        }
        int temp = arrayToSort[i];
        arrayToSort[i] = arrayToSort[j];
        arrayToSort[j] = temp;
    }
}

package Sorting;

import java.util.Arrays;

public class BubbleSortTest {
    public static void main(String[] args) {
        int[] arrayToSort = {20, 35, -15, 7, 55, 1, -22};

        // Bubble Sort
        for(int lastSortedIndex = arrayToSort.length - 1; lastSortedIndex > 0; lastSortedIndex--) {
            for(int i = 0; i < lastSortedIndex; i++) {
                if(arrayToSort[i] > arrayToSort[i+1]) {
                    bubbleSortSwap(arrayToSort, i, i+1);
                }
            }
        }
        System.out.println(Arrays.toString(arrayToSort));
    }

    private static void bubbleSortSwap(int[] arrayToSort, int i, int j) {
        if(i == j) {
            return;
        }
        int temp = arrayToSort[i];
        arrayToSort[i] = arrayToSort[j];
        arrayToSort[j] = temp;
    }
}

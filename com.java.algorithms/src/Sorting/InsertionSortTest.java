package Sorting;


import java.util.Arrays;

public class InsertionSortTest {
    public static void main(String[] args) {
        int[] arrayToSort = {20, 35, -15, 7, 55, 1, -22};
        insertionSort(arrayToSort);
        System.out.println("Sorted Array in Ascending Order: ");
        System.out.println(Arrays.toString(arrayToSort));

    }

    private static void insertionSortSwap(int[] arrayToSort, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = arrayToSort[i];
        arrayToSort[i] = arrayToSort[j];
        arrayToSort[j] = temp;
    }

    private static void insertionSort(int array[]) {
        int size = array.length;

        for (int step = 1; step < size; step++) {
            int key = array[step];
            int j = step - 1;

            while (j >= 0 && key < array[j]) {
                array[j + 1] = array[j];
                --j;
            }

            array[j + 1] = key;
        }
    }
}

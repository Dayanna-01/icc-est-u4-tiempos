package controllers;

public class SortMethods {

    // 1. BURBUJA MEJORADO
    public void bubbleImproved(int[] arr) {
        boolean swapped = true;
        int n = arr.length;
        int limit = n - 1;

        while (swapped) {
            swapped = false;
            for (int i = 0; i < limit; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            limit--; 
        }
    }

    // 2. SHELL SORT
    public void shellSort(int[] arr) {
        int n = arr.length;
        int gap = n / 2;

        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }

                arr[j] = temp;
            }
            gap /= 2;
        }
    }

    // 3. MERGE SORT ----------------------------------------

    public void mergeSort(int[] arr) {
        mergeSortRecursive(arr, 0, arr.length - 1);
    }

    private void mergeSortRecursive(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = (left + right) / 2;

        mergeSortRecursive(arr, left, mid);
        mergeSortRecursive(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right) {

        int sizeL = mid - left + 1;
        int sizeR = right - mid;

        int[] L = new int[sizeL];
        int[] R = new int[sizeR];

        for (int i = 0; i < sizeL; i++) {
            L[i] = arr[left + i];
        }

        for (int i = 0; i < sizeR; i++) {
            R[i] = arr[mid + 1 + i];
        }

        int i = 0, j = 0, k = left;

        while (i < sizeL && j < sizeR) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < sizeL) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < sizeR) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}

package sorting;

public class HeapSort {

    public void sort(int[] arr) {

        int n = arr.length;

        // Build Max Heap
        for (int i = n / 2 - 1;
             i >= 0;
             i--) {

            heapify(arr, n, i);
        }

        // Extract Elements
        for (int i = n - 1;
             i > 0;
             i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr,
                         int n,
                         int root) {

        int largest = root;

        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < n &&
                arr[left] > arr[largest]) {

            largest = left;
        }

        if (right < n &&
                arr[right] > arr[largest]) {

            largest = right;
        }

        if (largest != root) {

            int temp = arr[root];
            arr[root] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    public void display(int[] arr) {

        for (int value : arr) {

            System.out.print(value + " ");
        }

        System.out.println();
    }
}
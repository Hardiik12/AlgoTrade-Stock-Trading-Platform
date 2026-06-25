package sorting;

public class RadixSort {

    public void sort(int[] arr) {

        int max = getMax(arr);

        for (int exp = 1;
             max / exp > 0;
             exp *= 10) {

            countingSort(arr, exp);
        }
    }

    private int getMax(int[] arr) {

        int max = arr[0];

        for (int value : arr) {

            if (value > max) {
                max = value;
            }
        }

        return max;
    }

    private void countingSort(int[] arr,
                              int exp) {

        int n = arr.length;

        int[] output =
                new int[n];

        int[] count =
                new int[10];

        for (int i = 0;
             i < n;
             i++) {

            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1;
             i < 10;
             i++) {

            count[i] += count[i - 1];
        }

        for (int i = n - 1;
             i >= 0;
             i--) {

            int digit =
                    (arr[i] / exp) % 10;

            output[count[digit] - 1] =
                    arr[i];

            count[digit]--;
        }

        for (int i = 0;
             i < n;
             i++) {

            arr[i] = output[i];
        }
    }

    public void display(int[] arr) {

        for (int value : arr) {

            System.out.print(
                    value + " "
            );
        }

        System.out.println();
    }
}
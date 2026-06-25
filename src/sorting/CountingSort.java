package sorting;

public class CountingSort {

    public void sort(int[] arr) {

        if (arr.length == 0)
            return;

        int max = arr[0];

        for (int value : arr) {

            if (value > max) {
                max = value;
            }
        }

        int[] count =
                new int[max + 1];

        // Count Frequency

        for (int value : arr) {

            count[value]++;
        }

        // Rebuild Sorted Array

        int index = 0;

        for (int i = 0;
             i < count.length;
             i++) {

            while (count[i] > 0) {

                arr[index++] = i;

                count[i]--;
            }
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
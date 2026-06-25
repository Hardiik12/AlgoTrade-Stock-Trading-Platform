package rangequeries;

public class FenwickTree {

    private int[] bit;
    private int size;

    public FenwickTree(int size) {

        this.size = size;
        bit = new int[size + 1];
    }

    // Update Value
    public void update(int index, int value) {

        index++;

        while (index <= size) {

            bit[index] += value;

            index += index & (-index);
        }
    }

    // Prefix Sum
    public int getPrefixSum(int index) {

        index++;

        int sum = 0;

        while (index > 0) {

            sum += bit[index];

            index -= index & (-index);
        }

        return sum;
    }

    // Range Sum
    public int getRangeSum(int left,
                           int right) {

        if (left == 0) {

            return getPrefixSum(right);
        }

        return getPrefixSum(right)
                - getPrefixSum(left - 1);
    }

    // Build Tree
    public void build(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            update(i, arr[i]);
        }
    }

    // Display Tree
    public void display() {

        System.out.println(
                "\nFenwick Tree:"
        );

        for (int i = 1; i <= size; i++) {

            System.out.print(
                    bit[i] + " "
            );
        }

        System.out.println();
    }
}
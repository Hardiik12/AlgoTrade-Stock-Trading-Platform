package rangequeries;

public class SegmentTree {

    private int[] tree;
    private int n;

    public SegmentTree(int[] arr) {

        n = arr.length;

        tree = new int[4 * n];

        build(arr, 0, n - 1, 1);
    }

    // Build Tree
    private void build(int[] arr,
                       int start,
                       int end,
                       int node) {

        if (start == end) {

            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, start, mid, 2 * node);

        build(arr, mid + 1, end,
                2 * node + 1);

        tree[node] =
                Math.max(tree[2 * node],
                        tree[2 * node + 1]);
    }

    // Maximum Query
    public int queryMax(int left,
                        int right) {

        return queryMax(1,
                0,
                n - 1,
                left,
                right);
    }

    private int queryMax(int node,
                         int start,
                         int end,
                         int left,
                         int right) {

        if (right < start ||
                left > end) {

            return Integer.MIN_VALUE;
        }

        if (left <= start &&
                end <= right) {

            return tree[node];
        }

        int mid = (start + end) / 2;

        int p1 =
                queryMax(2 * node,
                        start,
                        mid,
                        left,
                        right);

        int p2 =
                queryMax(2 * node + 1,
                        mid + 1,
                        end,
                        left,
                        right);

        return Math.max(p1, p2);
    }

    // Update Price
    public void update(int index,
                       int value) {

        update(1,
                0,
                n - 1,
                index,
                value);
    }

    private void update(int node,
                        int start,
                        int end,
                        int index,
                        int value) {

        if (start == end) {

            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid) {

            update(2 * node,
                    start,
                    mid,
                    index,
                    value);
        }
        else {

            update(2 * node + 1,
                    mid + 1,
                    end,
                    index,
                    value);
        }

        tree[node] =
                Math.max(tree[2 * node],
                        tree[2 * node + 1]);
    }

    // Display Tree
    public void displayTree() {

        System.out.println(
                "\nSegment Tree:"
        );

        for (int i = 1; i < 2 * n; i++) {

            if (tree[i] != 0) {

                System.out.print(
                        tree[i] + " "
                );
            }
        }

        System.out.println();
    }
}
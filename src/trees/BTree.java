package trees;

public class BTree {

    private static final int T = 3; // Minimum Degree

    class Node {

        int n;
        int[] keys = new int[2 * T - 1];

        Node[] children = new Node[2 * T];

        boolean leaf = true;

        Node() {
            n = 0;
        }
    }

    private Node root;

    public BTree() {
        root = new Node();
    }

    // Search
    public boolean search(int key) {
        return search(root, key);
    }

    private boolean search(Node node, int key) {

        int i = 0;

        while (i < node.n && key > node.keys[i]) {
            i++;
        }

        if (i < node.n && key == node.keys[i]) {
            return true;
        }

        if (node.leaf) {
            return false;
        }

        return search(node.children[i], key);
    }

    // Insert
    public void insert(int key) {

        Node r = root;

        if (r.n == (2 * T - 1)) {

            Node s = new Node();

            root = s;

            s.leaf = false;
            s.children[0] = r;

            splitChild(s, 0, r);

            insertNonFull(s, key);

        } else {

            insertNonFull(r, key);
        }
    }

    private void insertNonFull(Node node, int key) {

        int i = node.n - 1;

        if (node.leaf) {

            while (i >= 0 && key < node.keys[i]) {

                node.keys[i + 1] = node.keys[i];
                i--;
            }

            node.keys[i + 1] = key;
            node.n++;

        } else {

            while (i >= 0 && key < node.keys[i]) {
                i--;
            }

            i++;

            if (node.children[i].n == (2 * T - 1)) {

                splitChild(node, i, node.children[i]);

                if (key > node.keys[i]) {
                    i++;
                }
            }

            insertNonFull(node.children[i], key);
        }
    }

    private void splitChild(Node parent,
                            int index,
                            Node fullChild) {

        Node newNode = new Node();

        newNode.leaf = fullChild.leaf;
        newNode.n = T - 1;

        for (int j = 0; j < T - 1; j++) {

            newNode.keys[j] =
                    fullChild.keys[j + T];
        }

        if (!fullChild.leaf) {

            for (int j = 0; j < T; j++) {

                newNode.children[j] =
                        fullChild.children[j + T];
            }
        }

        fullChild.n = T - 1;

        for (int j = parent.n;
             j >= index + 1;
             j--) {

            parent.children[j + 1] =
                    parent.children[j];
        }

        parent.children[index + 1] = newNode;

        for (int j = parent.n - 1;
             j >= index;
             j--) {

            parent.keys[j + 1] =
                    parent.keys[j];
        }

        parent.keys[index] =
                fullChild.keys[T - 1];

        parent.n++;
    }

    // Display
    public void display() {
        display(root);
        System.out.println();
    }

    private void display(Node node) {

        int i;

        for (i = 0; i < node.n; i++) {

            if (!node.leaf) {
                display(node.children[i]);
            }

            System.out.print(node.keys[i] + " ");
        }

        if (!node.leaf) {
            display(node.children[i]);
        }
    }
}
package trees;

import java.util.ArrayList;
import java.util.List;

public class BPlusTree {

    class Node {

        boolean isLeaf;

        List<Integer> keys;

        List<Node> children;

        Node next;

        Node(boolean isLeaf) {
            this.isLeaf = isLeaf;
            keys = new ArrayList<>();
            children = new ArrayList<>();
            next = null;
        }
    }

    private Node root;

    private final int ORDER = 3;

    public BPlusTree() {
        root = new Node(true);
    }

    // Insert (Simplified)
    public void insert(int key) {

        Node current = root;

        while (!current.isLeaf) {
            current = current.children.get(
                    current.children.size() - 1);
        }

        int pos = 0;

        while (pos < current.keys.size()
                && current.keys.get(pos) < key) {
            pos++;
        }

        current.keys.add(pos, key);

        if (current.keys.size() >= ORDER) {
            splitLeaf(current);
        }
    }

    private void splitLeaf(Node leaf) {

        Node newLeaf = new Node(true);

        int mid = leaf.keys.size() / 2;

        while (leaf.keys.size() > mid) {

            newLeaf.keys.add(
                    leaf.keys.remove(mid)
            );
        }

        newLeaf.next = leaf.next;
        leaf.next = newLeaf;

        if (leaf == root) {

            Node newRoot = new Node(false);

            newRoot.keys.add(
                    newLeaf.keys.get(0)
            );

            newRoot.children.add(leaf);
            newRoot.children.add(newLeaf);

            root = newRoot;
        }
    }

    // Search
    public boolean search(int key) {

        Node current = root;

        while (!current.isLeaf) {

            int i = 0;

            while (i < current.keys.size()
                    && key >= current.keys.get(i)) {
                i++;
            }

            current = current.children.get(i);
        }

        return current.keys.contains(key);
    }

    // Range Query
    public void rangeQuery(int start,
                           int end) {

        Node current = root;

        while (!current.isLeaf) {
            current = current.children.get(0);
        }

        System.out.println(
                "\nRange Query Results:"
        );

        while (current != null) {

            for (Integer key : current.keys) {

                if (key >= start &&
                        key <= end) {

                    System.out.print(
                            key + " "
                    );
                }
            }

            current = current.next;
        }

        System.out.println();
    }

    // Display Leaf Nodes
    public void display() {

        Node current = root;

        while (!current.isLeaf) {
            current = current.children.get(0);
        }

        System.out.println(
                "\nB+ Tree Leaf Nodes:"
        );

        while (current != null) {

            System.out.print(
                    current.keys + " -> "
            );

            current = current.next;
        }

        System.out.println("NULL");
    }
}
package trees;

import model.Stock;

public class BST {

    class Node {
        Stock stock;
        Node left;
        Node right;

        Node(Stock stock) {
            this.stock = stock;
        }
    }

    private Node root;

    // Insert Stock
    public void insert(Stock stock) {
        root = insertRec(root, stock);
    }

    private Node insertRec(Node root, Stock stock) {

        if (root == null) {
            return new Node(stock);
        }

        if (stock.getStockId() < root.stock.getStockId()) {
            root.left = insertRec(root.left, stock);
        }
        else if (stock.getStockId() > root.stock.getStockId()) {
            root.right = insertRec(root.right, stock);
        }

        return root;
    }

    // Search Stock
    public Stock search(int stockId) {

        Node result = searchRec(root, stockId);

        if (result == null) {
            return null;
        }

        return result.stock;
    }

    private Node searchRec(Node root, int stockId) {

        if (root == null || root.stock.getStockId() == stockId) {
            return root;
        }

        if (stockId < root.stock.getStockId()) {
            return searchRec(root.left, stockId);
        }

        return searchRec(root.right, stockId);
    }

    // Display Stocks (Inorder)
    public void displayInorder() {
        inorder(root);
    }

    private void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(root.stock);
            System.out.println("----------------------");

            inorder(root.right);
        }
    }

    // Delete Stock
    public void delete(int stockId) {
        root = deleteRec(root, stockId);
    }

    private Node deleteRec(Node root, int stockId) {

        if (root == null) {
            return null;
        }

        if (stockId < root.stock.getStockId()) {
            root.left = deleteRec(root.left, stockId);
        }
        else if (stockId > root.stock.getStockId()) {
            root.right = deleteRec(root.right, stockId);
        }
        else {

            // Node with one child or no child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Node with two children
            Node successor = minValue(root.right);

            root.stock = successor.stock;

            root.right =
                    deleteRec(root.right,
                            successor.stock.getStockId());
        }

        return root;
    }

    private Node minValue(Node root) {

        Node current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }
}
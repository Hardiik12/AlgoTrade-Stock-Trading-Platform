package trees;

import model.Stock;

public class AVLTree {

    class Node {

        Stock stock;
        Node left;
        Node right;
        int height;

        Node(Stock stock) {
            this.stock = stock;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return node == null ? 0 :
                height(node.left) - height(node.right);
    }

    private Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(
                height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(
                height(x.left),
                height(x.right)) + 1;

        return x;
    }

    private Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(
                height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(
                height(y.left),
                height(y.right)) + 1;

        return y;
    }

    public void insert(Stock stock) {
        root = insertRec(root, stock);
    }

    private Node insertRec(Node node,
                           Stock stock) {

        if(node == null)
            return new Node(stock);

        if(stock.getStockId()
                < node.stock.getStockId()) {

            node.left =
                    insertRec(node.left, stock);

        } else if(stock.getStockId()
                > node.stock.getStockId()) {

            node.right =
                    insertRec(node.right, stock);
        }

        node.height =
                1 + Math.max(
                        height(node.left),
                        height(node.right));

        int balance =
                getBalance(node);

        if(balance > 1)
            return rightRotate(node);

        if(balance < -1)
            return leftRotate(node);

        return node;
    }

    public void displayInorder() {
        inorder(root);
    }

    private void inorder(Node node) {

        if(node != null) {

            inorder(node.left);

            System.out.println(node.stock);
            System.out.println("----------------");

            inorder(node.right);
        }
    }
}
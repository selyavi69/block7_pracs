package practice30.task3;

import practice30.task1.BinaryTree;
import practice30.task1.BinaryTree.Node;
import java.util.ArrayDeque;

public class BinarySearchTree {
    private Node root;

    public void add(int key) {
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        if (node == null) return new Node(key);
        if (key < node.key) node.left = insert(node.left, key);
        if (key > node.key) node.right = insert(node.right, key);
        return node;
    }

    public boolean contains(int key) {
        Node node = root;
        while (node != null) {
            if (node.key == key) return true;
            node = key < node.key ? node.left : node.right;
        }
        return false;
    }

    private Node minimum(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private Node maximum(Node node) {
        while (node.right != null) node = node.right;
        return node;
    }

    private Node delete(Node node, int key) {
        if (node == null) return null;
        if (key < node.key) node.left = delete(node.left, key);
        else if (key > node.key) node.right = delete(node.right, key);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            node.key = minimum(node.right).key;
            node.right = delete(node.right, node.key);
        }
        return node;
    }

    private static boolean ordered(Node node, long low, long high) {
        if (node == null) return true;
        return low < node.key && node.key < high
                && ordered(node.left, low, node.key) && ordered(node.right, node.key, high);
    }

    private static void printInOrder(Node node) {
        if (node == null) return;
        printInOrder(node.left);
        System.out.print(node.key + " ");
        printInOrder(node.right);
    }

    private void print() {
        ArrayDeque<Node> stack = new ArrayDeque<>();
        Node node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            System.out.print(node.key + " ");
            node = node.right;
        }
        System.out.println();
    }

    private static int experiment(boolean balancedStart) {
        BinarySearchTree tree = new BinarySearchTree();
        if (balancedStart) {
            for (int key : new int[]{32, 16, 48}) tree.add(key);
        }
        for (int start : new int[]{1, 2}) {
            for (int key = start; key <= 64; key += 2) {
                if (!tree.contains(key)) tree.add(key);
            }
        }
        return BinaryTree.height(tree.root);
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        for (int key : new int[]{8, 4, 12, 2, 6, 10, 14, 1, 5, 7}) tree.add(key);
        printInOrder(tree.root);
        System.out.println();
        System.out.println("Минимум: " + tree.minimum(tree.root).key);
        System.out.println("Максимум: " + tree.maximum(tree.root).key);
        tree.root = tree.delete(tree.root, 4);
        tree.print();
        System.out.println("Дерево поисковое: " + ordered(tree.root, Long.MIN_VALUE, Long.MAX_VALUE));
        tree.root = null;
        System.out.println("После очистки узлов: " + BinaryTree.size(tree.root));
        System.out.println("Сначала нечётные, высота в уровнях: " + experiment(false));
        System.out.println("Сначала 32, 16, 48, высота в уровнях: " + experiment(true));
    }
}

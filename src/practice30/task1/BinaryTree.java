package practice30.task1;

public class BinaryTree {
    public static class Node {
        public int key;
        public Node left;
        public Node right;

        public Node(int key) {
            this.key = key;
        }
    }

    public static int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static int size(Node node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    private static int levelSize(Node node, int level) {
        if (node == null) return 0;
        if (level == 1) return 1;
        return levelSize(node.left, level - 1) + levelSize(node.right, level - 1);
    }

    public static int width(Node root) {
        int max = 0;
        int levels = height(root);
        for (int level = 1; level <= levels; level++) {
            max = Math.max(max, levelSize(root, level));
        }
        return max;
    }

    public static boolean contains(Node node, int key) {
        if (node == null) return false;
        return node.key == key || contains(node.left, key) || contains(node.right, key);
    }

    public static void mirror(Node node) {
        if (node == null) return;
        Node temp = node.left;
        node.left = node.right;
        node.right = temp;
        mirror(node.left);
        mirror(node.right);
    }

    public static boolean equal(Node a, Node b) {
        if (a == null || b == null) return a == b;
        return a.key == b.key && equal(a.left, b.left) && equal(a.right, b.right);
    }

    private static Node example() {
        Node root = new Node(8);
        root.left = new Node(4);
        root.right = new Node(12);
        root.left.right = new Node(6);
        return root;
    }

    public static void main(String[] args) {
        Node root = example();
        Node copy = example();
        System.out.println("Высота в уровнях: " + height(root));
        System.out.println("Ширина: " + width(root));
        System.out.println("Количество узлов: " + size(root));
        System.out.println("Есть ключ 6: " + contains(root, 6));
        System.out.println("Деревья равны: " + equal(root, copy));
        mirror(copy);
        System.out.println("После отражения слева от корня: " + copy.left.key);
        System.out.println("Деревья равны: " + equal(root, copy));
    }
}

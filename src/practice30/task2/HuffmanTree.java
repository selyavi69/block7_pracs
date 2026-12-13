package practice30.task2;

import java.util.Comparator;
import java.util.PriorityQueue;

public class HuffmanTree {
    private record Node(int weight, Node left, Node right) {}

    private static void printCodes(Node node, String code) {
        if (node.left == null) {
            System.out.println(node.weight + " — " + code);
            return;
        }
        printCodes(node.left, code + "0");
        printCodes(node.right, code + "1");
    }

    public static void main(String[] args) {
        int[] weights = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};
        PriorityQueue<Node> nodes = new PriorityQueue<>(Comparator.comparingInt(Node::weight));
        for (int weight : weights) nodes.add(new Node(weight, null, null));
        while (nodes.size() > 1) {
            Node left = nodes.remove();
            Node right = nodes.remove();
            nodes.add(new Node(left.weight + right.weight, left, right));
        }
        printCodes(nodes.remove(), "");
    }
}

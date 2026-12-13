package practice31.task1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class ProcessorTree {
    private static class Node {
        Processor record;
        int minimum;
        final List<Node> children = new ArrayList<>(4);

        Node(Processor record) {
            this.record = record;
            minimum = record.key();
        }

        Node(Node left, Node right) {
            children.add(left);
            children.add(right);
            update();
        }

        void update() {
            minimum = children.get(0).minimum;
        }

        int branch(int key) {
            int i = children.size() - 1;
            while (i > 0 && key < children.get(i).minimum) i--;
            return i;
        }

        String label() {
            if (record != null) return Integer.toString(minimum);
            return children.get(1).minimum + " " +
                    (children.size() == 3 ? children.get(2).minimum : "–");
        }
    }

    private Node root;

    public boolean contains(int key) {
        Node node = root;
        if (node == null) return false;
        while (node.record == null) node = node.children.get(node.branch(key));
        return node.minimum == key;
    }

    public boolean add(Processor record) {
        if (contains(record.key())) return false;
        Node leaf = new Node(record);
        if (root == null) root = leaf;
        else if (root.record != null) {
            root = leaf.minimum < root.minimum ? new Node(leaf, root) : new Node(root, leaf);
        } else {
            Node right = insert(root, leaf);
            if (right != null) root = new Node(root, right);
        }
        return true;
    }

    private Node insert(Node node, Node leaf) {
        int i = node.branch(leaf.minimum);
        Node child = node.children.get(i);
        if (child.record != null) {
            if (child.minimum < leaf.minimum) i++;
            node.children.add(i, leaf);
        } else {
            Node right = insert(child, leaf);
            if (right != null) node.children.add(i + 1, right);
        }
        node.update();
        if (node.children.size() < 4) return null;
        return new Node(node.children.remove(2), node.children.remove(2));
    }

    public boolean remove(int key) {
        if (!contains(key)) return false;
        if (root.record != null) root = null;
        else {
            remove(root, key);
            if (root.children.size() == 1) root = root.children.get(0);
        }
        return true;
    }

    private void remove(Node node, int key) {
        int i = node.branch(key);
        Node child = node.children.get(i);
        if (child.record != null) node.children.remove(i);
        else {
            remove(child, key);
            if (child.children.size() == 1) repair(node, i);
        }
        node.update();
    }

    private void repair(Node parent, int i) {
        Node child = parent.children.get(i);
        Node left = i > 0 ? parent.children.get(i - 1) : null;
        Node right = i + 1 < parent.children.size() ? parent.children.get(i + 1) : null;
        if (left != null && left.children.size() == 3) {
            child.children.add(0, left.children.remove(2));
            child.update();
        } else if (right != null && right.children.size() == 3) {
            child.children.add(right.children.remove(0));
            right.update();
        } else if (left != null) {
            left.children.addAll(child.children);
            parent.children.remove(i);
        } else {
            child.children.addAll(right.children);
            parent.children.remove(i + 1);
        }
    }

    public List<String> fileLines() {
        List<String> lines = new ArrayList<>();
        if (root != null) collect(root, lines);
        return lines;
    }

    private void collect(Node node, List<String> lines) {
        if (node.record != null) lines.add(node.record.fileLine());
        else for (Node child : node.children) collect(child, lines);
    }

    private record Visit(Node node, int level, boolean ready) {}

    public void print(int variant) {
        if (root == null) {
            System.out.println("Дерево пусто.");
            return;
        }
        ArrayDeque<Visit> stack = new ArrayDeque<>();
        List<List<String>> levels = new ArrayList<>();
        List<String> order = new ArrayList<>();
        stack.push(new Visit(root, 1, false));
        while (!stack.isEmpty()) {
            Visit visit = stack.pop();
            Node node = visit.node;
            int level = visit.level;
            if (!visit.ready && (variant == 3 || variant == 5)) {
                stack.push(new Visit(node, level, true));
            } else if (variant <= 2) {
                if (levels.size() < level) levels.add(new ArrayList<>());
                levels.get(level - 1).add(node.label());
            } else {
                String label = node.label();
                if (variant >= 5) label += " (уровень " + level + ")";
                order.add(label);
            }
            if (!visit.ready) {
                for (int i = node.children.size() - 1; i >= 0; i--) {
                    stack.push(new Visit(node.children.get(i), level + 1, false));
                }
            }
        }
        if (variant <= 2) {
            if (variant == 1) java.util.Collections.reverse(levels);
            for (List<String> row : levels) System.out.println(String.join(", ", row));
        } else System.out.println(String.join(", ", order));
    }
}

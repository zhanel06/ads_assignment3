import java.util.Iterator;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Node> {

    public class Node {
        K key;
        V value;
        Node left, right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    private Node root;
    private int size = 0;

    public int size() {
        return size;
    }

    public void put(K key, V value) {
        Node newNode = new Node(key, value);

        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;

        while (true) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                if (current.left == null) {
                    current.left = newNode;
                    size++;
                    return;
                }
                current = current.left;
            } else if (cmp > 0) {
                if (current.right == null) {
                    current.right = newNode;
                    size++;
                    return;
                }
                current = current.right;
            } else {
                current.value = value;
                return;
            }
        }
    }

    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) current = current.left;
            else if (cmp > 0) current = current.right;
            else return current.value;
        }
        return null;
    }

    public void delete(K key) {
        root = deleteNode(root, key);
    }

    private Node deleteNode(Node root, K key) {
        Node parent = null;
        Node current = root;

        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (key.compareTo(current.key) < 0)
                current = current.left;
            else
                current = current.right;
        }

        if (current == null) return root;

        if (current.left != null && current.right != null) {
            Node successorParent = current;
            Node successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            current.key = successor.key;
            current.value = successor.value;

            current = successor;
            parent = successorParent;
        }

        Node child = (current.left != null) ? current.left : current.right;

        if (parent == null) return child;

        if (parent.left == current)
            parent.left = child;
        else
            parent.right = child;

        size--;
        return root;
    }

    public Iterator<Node> iterator() {
        return new Iterator<Node>() {

            Stack<Node> stack = new Stack<>();
            Node current = root;

            public boolean hasNext() {
                return current != null || !stack.isEmpty();
            }

            public Node next() {
                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }

                Node node = stack.pop();
                current = node.right;
                return node;
            }
        };
    }
}
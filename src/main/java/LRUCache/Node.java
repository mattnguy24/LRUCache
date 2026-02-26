package LRUCache;

public class Node {
    int value;
    int key;
    Node next = null;
    Node prev = null;
    public Node(int key, int value) {
        this.value = value;
        this.key = key;
    }
}

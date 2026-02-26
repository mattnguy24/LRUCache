package LRUCache;
import java.util.HashMap;


public class LRUCache {
    int capacity;
    Node head;
    Node tail;
    HashMap<Integer, Node> cache = new HashMap<>();
    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!this.cache.containsKey(key)) {
            return -1;
        }
        Node selectedNode = this.cache.get(key);
        toHead(selectedNode);
        return selectedNode.value;
    }
    public void put(int key, int value) {
        if (this.cache.isEmpty()) {
            Node newNode = new Node(key, value);
            this.head = newNode;
            this.tail = newNode;
            this.cache.put(key, newNode);
        }
        else if (this.cache.containsKey(key)) {
            Node currentNode = this.cache.get(key);
            currentNode.value = value;
            toHead(currentNode);
        }
        else {
            Node newNode = new Node(key, value);
            this.cache.put(key, newNode);
            toHead(newNode);
            if (this.cache.size() > this.capacity) {
                delete();
            }
        }
    }
    private void delete() {
        if (tail == null) {
            return;
        }
        this.cache.remove(this.tail.key);
        this.tail = tail.next;
        if (this.tail != null) {
            this.tail.prev = null;
        }
    }

    private void toHead(Node node) {
        if (node == this.head) {
            return;
        }
        else if (node == this.tail) {
            this.tail = node.next;
            if (this.tail != null) {
                this.tail.prev = null;
            }
        }
        else {
            if (node.prev != null) {
                node.prev.next = node.next;
            }
            if (node.next != null) {
                node.next.prev = node.prev;
            }
        }
        node.prev = this.head;
        node.next = null;
        if (this.head != null) {
            this.head.next = node;
        }
        this.head = node;
        if (this.tail == null) {
            this.tail = this.head;
        }
    }
    public void printAll() {
        Node temp = this.head;
        System.out.print("[");
        while (temp != null) {
            if (temp != tail) {
                System.out.print(temp.value + ", ");
            }
            else {
                System.out.print(temp.value);
            }
            temp = temp.prev;
        }
        System.out.print("]\n");
    }
}

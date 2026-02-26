package main;
import LRUCache.LRUCache;

public class Main {
    public static void main(String[] args) {
        // example sage
        LRUCache LRUCache = new LRUCache(2);
        LRUCache.put(1, 1);
        LRUCache.printAll();
        LRUCache.put(2, 2);
        LRUCache.printAll();
        LRUCache.get(1);
        LRUCache.printAll();
        LRUCache.put(3, 3);
        LRUCache.printAll();
        LRUCache.put(4, 4);
        LRUCache.printAll();
        LRUCache.get(1);
        LRUCache.printAll();
        LRUCache.get(3);
        LRUCache.printAll();
        LRUCache.get(4);
        LRUCache.printAll();
    }
}
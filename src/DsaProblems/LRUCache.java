package DsaProblems;


import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;

    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }


    private void removeNode(Node node) {

        Node previous = node.prev;
        Node next = node.next;

        previous.next = next;
        next.prev = previous;
    }


    private void addToTail(Node node) {

        Node previous = tail.prev;

        previous.next = node;
        node.prev = previous;

        node.next = tail;
        tail.prev = node;
    }


    private void moveToTail(Node node) {

        removeNode(node);
        addToTail(node);
    }


    private Node removeLRU() {

        Node lruNode = head.next;

        removeNode(lruNode);

        return lruNode;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        moveToTail(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            moveToTail(node);

            return;
        }

        Node newNode = new Node(key, value);

        map.put(key, newNode);

        addToTail(newNode);

        if (map.size() > capacity) {

            Node lruNode = removeLRU();

            map.remove(lruNode.key);
        }
    }

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        System.out.println(cache.get(1)); // 10

        cache.put(2, 20);
        cache.put(3, 30);

        System.out.println(cache.get(2)); // 20
        System.out.println(cache.get(1)); // -1
    }
}

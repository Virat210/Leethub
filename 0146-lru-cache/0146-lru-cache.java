import java.util.HashMap;
import java.util.Map;

// Solution: HashMap + Doubly Linked List
class LRUCache {
    // Each node stores one cache entry
    private static class Node {
        int key;
        int value;
        
        Node prev;
        Node next;

        // Constructor 
        Node (int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    // key -> corresponding node in the doubly linked list 
    private final Map<Integer, Node> cache;
    private final int capacity; 

    // Dummy nodes simplify insertion/removal
    // head.next = LRU node
    // tail.prev = MRU node
    // head <-> LRU <-> ... <-> MRU <-> tail
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();

        // Dummy nodes don't represent actual cache entries
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);

        // Initially, head <-> tail
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = cache.get(key);

        // Key doesn't exist
        if (node == null) {
            return -1;
        }

        // We just accessed this key, so it becomes the MRU
        removeNode(node);
        addToMostRecent(node);
        
        return node.value;
    }
    
    public void put(int key, int value) {
        // Case 1 - key already exists
        if (cache.containsKey(key)) {
            Node node = cache.get(key);

            // Update its value
            node.value=value;

            // Updating counts as using the key, so move to MRU position
            removeNode(node);
            addToMostRecent(node);

            return;
        }

                // Case 2 - key doesn't exist
        Node newNode = new Node(key, value);
        
        // Add to HashMap
        cache.put(key, newNode);

        // New entires are automatically MRU
        addToMostRecent(newNode);

        // If capacity exceeded, evict the LRU node
        if (cache.size() > capacity) {
            // 1st real node after dummy head is the LRU node
            Node leastRecent = head.next;

            // Remove from linked list
            removeNode(leastRecent);

            // Remove from HashMap
            cache.remove(leastRecent.key);
        }
    }

    // Remove a node from its current position:
    // Before: A <-> Node <-> B
    // After: A <-> B
    // O(1)
    private void removeNode(Node node) {
        Node previous = node.prev;
        Node next = node.next;

        previous.next = next;
        next.prev = previous;
    }

    // Add node immediately before tail
    // tail.prev is always the current MRU node

    // Before: ... <-> old MRU <-> tail
    // After: ... <-> old MRU <-> node <-> tail
    // O(1)
    private void addToMostRecent(Node node) {
        Node oldMostRecent = tail.prev;

        oldMostRecent.next = node;
        node.prev = oldMostRecent;

        node.next = tail;
        tail.prev = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
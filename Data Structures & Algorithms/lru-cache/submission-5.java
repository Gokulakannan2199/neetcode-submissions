class Node {
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int value) {
        this.key = key;
        this.val = value;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {
    private Map<Integer, Node> cache;
    private Node left, right;
    private int capacity;


    public LRUCache(int capacity) { 
        this.cache = new HashMap<>();
        this.left = new Node(0, 0);
        this.right = new Node(0, 0);
        this.left.next = this.right;
        this.right.prev = this.left; 
        this.capacity = capacity;
    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node nxt = node.next;
        prev.next = nxt;
        nxt.prev = prev;
    }

    private void insert(Node node) {
        Node prev = this.right.prev;
        prev.next = node;
        node.prev = prev;
        node.next = this.right;
        this.right.prev = node;
    }
    
    public int get(int key) {
        if(this.cache.containsKey(key)) {
            Node node = this.cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(this.cache.containsKey(key)) {
            remove(cache.get(key));
        }
        Node newNode = new Node(key, value);
        this.cache.put(key, newNode);
        insert(newNode);
        if(this.cache.size() > capacity) {
            Node lru = this.left.next;
            remove(lru);
            this.cache.remove(lru.key);
        }
        
    }
}

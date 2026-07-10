
//Double linked Node
class Node{
    int key;
    int val;
    Node prev;
    Node next;
    public Node(int key, int val) {
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {
    int capacity;

    //Least Recently Used
    private Node left;
    //Most Recently Used
    private Node right;
//Holds keys
    private HashMap<Integer,Node> cache;

    public LRUCache(int capacity) {
        cache = new HashMap<>();
        this.capacity = capacity;
        this.left = new Node(0, 0);
        this.right = new Node(0, 0);

//pointing to "LRU and MRU"
        this.left.next = this.right;
        this.right.prev = this.left;
    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node node = cache.get(key);
            //update the position
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        //Key already exists, move to back
        if(cache.containsKey(key)){
            remove(cache.get(key));
        }
        Node newNode = new Node(key,value);
        cache.put(key,newNode);
        insert(newNode);

        if(cache.size()>capacity){
            Node lru = this.left.next;
            remove(lru);
            cache.remove(lru.key);
        }
    }

//removes node
    private void remove(Node node) {
        Node prev = node.prev;
        Node nxt = node.next;
        prev.next = nxt;
        nxt.prev = prev;
    }

//inserts a node 
    private void insert(Node node) {
        //
        Node prev = this.right.prev;

        prev.next = node;
        node.prev = prev;
        node.next = this.right;
        this.right.prev = node;
    }
}

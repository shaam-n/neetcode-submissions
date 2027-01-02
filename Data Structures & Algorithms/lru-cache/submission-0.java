class Node{
    int key;
    int val;
    Node prev;
    Node next;

    Node(int key, int val){
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}


class LRUCache {
    private int capacity;
    private HashMap<Integer,Node> map;
    private Node left;
    private Node right;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.left = new Node(0,0);
        this.right = new Node(0,0);

        this.left.next = this.right;
        this.right.prev = this.left;
    }

    public void insert(Node node){
        Node leftPrev = right.prev;
        leftPrev.next = node;
        node.prev = leftPrev;
        node.next = right;
        right.prev = node; 
    }

    public void remove(Node node){
        Node leftNode = node.prev;
        Node rightNode = node.next;

        leftNode.next = rightNode;
        rightNode.prev = leftNode;

        node.prev = null;
        node.next = null;
    }
    
    public int get(int key) {
      if(map.containsKey(key)){
        remove(map.get(key));
        insert(map.get(key));

        return map.get(key).val;
      }

      return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }

        Node newNode = new Node(key,value);
        insert(newNode);
        map.put(key,newNode);

        if(capacity < map.size()){
            Node lru = left.next;
            remove(lru);
            map.remove(lru.key);
        }
    }
}

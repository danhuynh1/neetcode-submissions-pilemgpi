/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> oldToCopy = new HashMap<>();
        oldToCopy.put(null,null);

        //put copy of nodes into a HashMap that don't point to anything

        Node cur = head;
        while (cur !=null){
            Node copy = new Node(cur.val);
            oldToCopy.put(cur,copy);
            cur = cur.next;
        }

//go back to head
//set the pointers to the appropriate pointers.
        cur = head;
        while (cur!=null){
            Node copy = oldToCopy.get(cur);
            copy.next = oldToCopy.get(cur.next);
            copy.random=oldToCopy.get(cur.random);
            cur=cur.next;
    
    
        }
        return oldToCopy.get(head);
    }

}

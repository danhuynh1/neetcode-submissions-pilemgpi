/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode current = head;
        ListNode previous = null;
        ListNode nextCurrent = null;


        while (current != null){

            nextCurrent = current.next;
            //Set Reverse Next to previous
            current.next = previous;
            //set the current to the previous
            previous = current;
            //set current to the former next
            current = nextCurrent;
        }
        return previous;
    }
}

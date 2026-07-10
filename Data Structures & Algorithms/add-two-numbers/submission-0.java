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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // Dummy head simplifies handling the result list
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        // Carry stores overflow when sum >= 10
        int carry = 0;

        // Continue while there are digits left in l1, l2, or a carry remaining
        while (l1 != null || l2 != null || carry != 0) {

            // Get current digit values, or 0 if list has ended
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            // Sum digits along with carry from previous step
            int sum = x + y + carry;

            // Update carry for next iteration
            carry = sum / 10;

            // Create new node with the current digit
            curr.next = new ListNode(sum % 10);
            curr = curr.next;

            // Move to next nodes if available
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // Return the result list (skipping dummy head)
        return dummy.next;
    }
}
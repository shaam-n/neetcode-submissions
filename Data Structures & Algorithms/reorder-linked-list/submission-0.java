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
    public void reorderList(ListNode head) {

        if(head == null || head.next == null)
            return;
        /*First we got to split the limkedlist into 2 halves*/

        ListNode slow = null;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = (slow == null) ? head : slow.next;
            fast = fast.next.next;
        }

        ListNode list1 = head;
        ListNode list2 = slow.next;
        slow.next = null;

        list2 = reverseLinkedList(list2);
        head = mergeAlternateLL(list1,list2);
        
    }

    public ListNode mergeAlternateLL(ListNode head1, ListNode head2){
        ListNode curr1 = head1;
        ListNode curr2 = head2;
        ListNode next1 = curr1;
        ListNode next2 = curr2;
        
        
        while(curr1 != null && curr2 != null){
            next1 = curr1.next;
            next2 = curr2.next;
            curr1.next = curr2;

            if(next1 == null)
                break;
            curr2.next = next1;
            curr1 = next1;
            curr2 = next2;
        }

        return head1;
    }

    public ListNode reverseLinkedList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode tmp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = tmp;
        }

        return prev;
    }
}

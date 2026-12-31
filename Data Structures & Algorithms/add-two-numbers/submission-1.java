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
        ListNode curr1 = l1;
        ListNode curr2 = l2;
        ListNode res = new ListNode(-1);
        int carry = 0;
        ListNode head = res;

        while (curr1 != null && curr2 != null) {
            int sum = curr1.val + curr2.val;
            res.next = new ListNode(sum % 10);
            carry = (sum / 10 > 0) ? sum / 10 : 0;
            res = res.next;
            curr1 = curr1.next;
            curr2 = curr2.next;
            if (carry != 0) {
                if (curr1 != null) {
                    curr1.val = curr1.val + carry;
                } else if (curr2 != null) {
                    curr2.val = curr2.val + carry;
                } else {
                    res.next = new ListNode(carry);
                    break;
                }
            }
        }

        while (curr1 != null) {
            res.next = new ListNode(curr1.val % 10);
            carry = (curr1.val / 10 > 0) ? curr1.val / 10 : 0;
            res = res.next;
            curr1 = curr1.next;

            if (carry != 0) {
                if (curr1 != null) {
                    curr1.val = curr1.val + carry;
                }
                else {
                    res.next = new ListNode(carry);
                    break;
                }
            }
        }

        while (curr2 != null) {
            res.next = new ListNode(curr2.val % 10);
            carry = (curr2.val / 10 > 0) ? curr2.val / 10 : 0;
            res = res.next;
            curr2 = curr2.next;

            if (carry != 0) {
                if (curr2 != null) {
                    curr2.val = curr2.val + carry;
                }
                else {
                    res.next = new ListNode(carry);
                    break;
                }
            }
        }

        head = head.next;
        return head;
    }
}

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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;
        int count = 1;
        while (count < left) {
            prev = curr;
            curr = curr.next;
            count++;
        }
        while (count <= right) {
            stack.push(curr);
            curr = curr.next;
            count++;
        }
        next = curr;
        ListNode newHead = stack.pop();
        if (prev == null) {
            head = newHead;
        } else {
            prev.next = newHead;
        }
        ListNode tail = newHead;
        while (!stack.isEmpty()) {
            tail.next = stack.pop();
            tail = tail.next;
        }
        tail.next = next;
        return head;
    }
}
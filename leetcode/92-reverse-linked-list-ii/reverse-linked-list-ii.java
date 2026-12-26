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
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = head;
        int count = 1;
        ListNode prev = dummy;
        while(count<left){
            prev = curr;
            curr = curr.next;
            count++;
        }
        Deque<ListNode> stack = new ArrayDeque<>();
        while(count <= right){
            stack.push(curr);
            curr = curr.next;
            count++;
        }
        ListNode next = curr;
        curr = prev;
        while(!stack.isEmpty()){
            curr.next = stack.pop();
            curr = curr.next;
        }
        curr.next = next;
        return dummy.next;
    }
}
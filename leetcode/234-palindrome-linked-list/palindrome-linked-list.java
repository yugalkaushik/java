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
    public boolean isPalindrome(ListNode head) {
        int count = 0;
        ListNode curr = head;
        while(curr != null){
            count++;
            curr = curr.next;
        }
        Deque<ListNode> stack = new ArrayDeque<>();
        int c = 0;
        curr = head;
        while(c<count/2){
            stack.push(curr);
            curr = curr.next;
            c++;
        }
        if(count % 2 != 0) {
            curr = curr.next;
        }
        while(curr != null){
            ListNode a = stack.pop();
            if(curr.val != a.val){
                return false;
            }
            curr = curr.next;
        }
        return true;
    }
}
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
        ListNode center = head;
        for(int i=0;i<count/2;i++){
            center = center.next;
            if(count%2==1 && i == (count/2)-1){
                center = center.next;
            }
        }
        ListNode prev = null;
        curr = center;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        center = prev;
        curr = head;
        while(center != null){
            if(center.val != curr.val){
                return false;
            }
            center = center.next;
            curr = curr.next;
        }
        return true;
    }
}
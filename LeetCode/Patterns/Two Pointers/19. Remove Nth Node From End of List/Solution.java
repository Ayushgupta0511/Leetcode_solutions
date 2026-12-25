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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        ListNode prev = null;
        int count = 0;
        int ans =0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        int target = count - n + 1;
        temp = head;
        if(count == 1 && target == 1){
            return null;
        }
        if(target > count){
            return null;
        }
        if(target == 1){
            return head.next;
        }
        while(temp != null){
            ans++;
            if(target == ans){
                prev.next = temp.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
}
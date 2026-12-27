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
    public ListNode deleteMiddle(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;
        ListNode store = head;
        int count = 0;
        int middle =-1;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        temp = store;
        if(count == 1){
            return null;
        }
        if(count == 2){
            head.next = null;
            return temp;
        }
        while(temp != null){
            middle++;
            if(middle == count /2){
                prev.next = temp.next;
                temp.next =null;
             }
             prev = temp;
             temp = temp.next;
        }
        return head;
    }
}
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
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        ListNode store = head;
        int count = 0;
        int even =0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        temp = store;
        while(temp != null){
            even++;
            ListNode current = temp;
            if(even == count/2 +1){
                // if(count % 2 == 0){
                    return current;
                // }
            }
            temp = temp.next;
        }
        return null;
    }
}
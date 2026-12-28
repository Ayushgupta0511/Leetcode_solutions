/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode store = headB;
        while(headA != null ){
            headB = store;
            while(headB != null){
                if(headA == headB){
                return headB;
        }
        headB = headB.next;
            }
            headA = headA.next;
        }
        return null;
    }
}
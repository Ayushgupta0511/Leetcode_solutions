/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode temp = head;
        Stack<ListNode> st = new Stack<>();
        // if( head == null || head.next == null){
        //     return false;
        // }
        while(temp != null){
            if(st.contains(temp)){
                return true;
            }
            st.push(temp);
            temp = temp.next;
        }
        return false;
    }
}
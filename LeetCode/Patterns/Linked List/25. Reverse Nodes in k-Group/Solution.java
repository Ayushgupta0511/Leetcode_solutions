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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode next = head;
        ListNode newhead = null;
        ListNode current = null;
        ListNode prev = null;
        int count =0;
        Stack<ListNode> st = new Stack<>();
        Stack<ListNode> stack = new Stack<>();
        Queue<ListNode> q = new LinkedList<>();
        while(temp != null){
            count++;
            st.push(temp);
            if(count == k){
                while(!st.isEmpty()){
                    q.add(st.pop());
                }
                count =0;
            }
            if(temp.next == null && count  < k){
                while(!st.isEmpty()){
                    stack.add(st.pop());
                }
            }
            while(!stack.isEmpty()){
                q.add(stack.pop());
            }
            temp = temp.next;
        }
        newhead = q.poll();
        current = newhead;
        newhead.next = current;
        while(!q.isEmpty()){
            prev = q.poll();
            current.next = prev;
            current = prev;
        }
        current.next =null;
        return newhead;
    }
}
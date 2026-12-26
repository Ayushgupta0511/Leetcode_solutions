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
    public ListNode reverseList(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode temp = head;
        if(temp == null){
            return null;
        }
        while(temp != null){
            stack.push(temp);
            temp= temp.next;
        }
        ListNode top = stack.pop();
        ListNode prev = top;
        while(!stack.isEmpty()){
                ListNode current = stack.pop();
                prev.next = current;
                prev =  current;
        }
            prev.next = null;
        return top;
    }
}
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
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }
}
// public class Solution {
//     public boolean hasCycle(ListNode head) {
//         ListNode temp = head;
//         Stack<ListNode> st = new Stack<>();
//         while(temp != null){
//             if(st.contains(temp)){
//                 return true;
//             }
//             st.push(temp);
//             temp = temp.next;
//         }
//         return false;
//     }
// }
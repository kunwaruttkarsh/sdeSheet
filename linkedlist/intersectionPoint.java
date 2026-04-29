public class intersectionPoint {
    
}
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
class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
      ListNode a = headA;
      ListNode b = headB;

      // one approach can be count size of both lists and move poiter of larger list difference of size times then we can compare 

      //this is approach where if point points to null then pointer becomes opposite lists head 
    //in this approach they will align even if they intersect at null
      //while(a!=b)
      while(a != b){
        a = (a == null) ? headB : a.next;
        b = (b == null) ? headA : b.next;
      }

      return a;
    }
}
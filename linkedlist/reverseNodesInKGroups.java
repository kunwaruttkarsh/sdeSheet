public class reverseNodesInKGroups {
    
}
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

        ListNode prevNode = null;
        ListNode temp = head;

        while(temp != null){

            ListNode kthNode = findKthNode(temp, k);

            if(kthNode == null){
              if(prevNode != null) prevNode.next = temp;
              break;
            }

            ListNode nextNode = kthNode.next;

            kthNode.next = null;
            ListNode newHead = reverse(temp);

            if(temp == head){
                head = newHead;
            }else{
                prevNode.next = newHead;
            }

            prevNode = temp;
            temp = nextNode;

        }

        return head;
        
    }

    public ListNode reverse(ListNode node){
        if(node == null) return null;
        ListNode prev = null;
        ListNode curr = node;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public ListNode findKthNode(ListNode temp, int k){
      k--;
       while(k > 0 && temp!= null){
        k--;
        temp = temp.next;
       }
       return temp;
    }
}
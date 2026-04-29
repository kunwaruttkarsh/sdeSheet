public class rotateList {
    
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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || k==0) return head;
        ListNode temp = head;
        int len = 0;

        while(temp != null){
            temp = temp.next;
            len++;
        }

        k = k%len;

        if(k==0) return head;

        int n = len - k;

        temp = head;

        while(n > 1){
           temp = temp.next;
           n--;

        }

        ListNode nextNode = temp.next;
        temp.next = null;

        temp = head;

        ListNode currHead1 = reverse(temp);
        ListNode currHead2 = reverse(nextNode);

        temp.next = currHead2;

        ListNode newHead = reverse(currHead1);

        return newHead;
    }

    ListNode reverse(ListNode head){
        if(head==null) return null;
        ListNode prev = null;
        ListNode curr = head;

        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }

        return prev;
    }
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
class Solution2 {
    public ListNode rotateRight(ListNode head, int k) {

        //concept of circular linked list 
        if(head == null || k==0) return head;
        ListNode tail = head;
        int len = 1;

        while(tail.next != null){
            tail = tail.next;
            len++;
        }

        k = k%len;

        tail.next = head;

        int n = len - k;

        ListNode temp = head;

        while(n > 1){
           temp = temp.next;
           n--;
        }

        head = temp.next;
        temp.next = null;

        return head;
        
    }

    
}
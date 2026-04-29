public class reorder {
    
}
class Solution {
    public void reorderList(ListNode head) {
       if(head == null || head.next == null) return;

       ListNode slow = head;
       ListNode fast = head;

       while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
       }


       ListNode second = reverse(slow.next);
       slow.next = null;
       ListNode first = head;

    

       while(first != null && second != null){

        ListNode temp1 = first.next;
        ListNode temp2 = second.next;

        first.next = second;
        second.next = temp1;

        first = temp1;
        second = temp2;
       }

      

    }

    ListNode reverse(ListNode head){
        if(head == null) return head;
        ListNode prev = null;
        ListNode curr = head;


        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
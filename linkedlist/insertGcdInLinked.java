public class insertGcdInLinked {
    
}
 class ListNode {
     int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode temp1 = head;
        ListNode temp2 = head.next;

        while (temp2 != null) {
            int value = gcd(temp1.val, temp2.val);
            ListNode gcdNode = new ListNode(value);
            gcdNode.next = temp2;
            temp1.next = gcdNode;

            temp1 = temp2;
            temp2 = temp2.next;
        }

        return head;
    }

    private int gcd(int x, int y) {
          if(x == 1 || y==1){
            return 1;
        }
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}

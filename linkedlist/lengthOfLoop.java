public class lengthOfLoop {
    
}
/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public int lengthOfLoop(Node head) {
        Node slow = head;
        Node fast = head;
        
        int len = 0;
        
        while(fast != null && fast.next != null){
            
            slow = slow.next;
            fast = fast.next.next;
            
            if(fast == slow){
                slow = slow.next;
                len++;
                while(slow != fast){
                    len++;
                    slow = slow.next;
                }
                break;
            }
        }
        return len;
        
    }
}
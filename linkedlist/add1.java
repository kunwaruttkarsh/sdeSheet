public class add1 {
    
}
class Solution {
    public Node addOne(Node head) {
        
        
        int carry = 1;
        Node temp = reverse(head);
        
        Node curr = temp;
        Node last = null;
        while(curr != null){
            int sum = carry + curr.data;
            curr.data = sum % 10;
            carry = sum / 10;
            last = curr;
            curr = curr.next;
    
        }
        
        if(carry != 0){
            last.next = new Node(carry);
        }
        
        return reverse(temp);
    }
    
    Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        
        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
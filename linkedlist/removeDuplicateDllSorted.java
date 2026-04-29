public class removeDuplicateDllSorted {

    
}
/*
class Node{
    int data;
    Node next, prev;
    Node(int x){
        this.data = x;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution {
    Node removeDuplicates(Node head) {
        Node temp = head;
        
        while(temp != null ){
            while(temp.next != null && temp.data == temp.next.data){
                temp.next = temp.next.next;
            }
            if(temp.next != null) temp.next.prev = temp;
            temp = temp.next;
            
        }
        return head;
    }
}
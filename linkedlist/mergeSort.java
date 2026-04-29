public class mergeSort {

    public static void main(String[] args) {
        
    }




    public Node mergeSort(Node head){
        if(head == null || head.next == null) return head;

        Node mid = findMiddle(head);
        Node low = head;
        Node high = mid.next;
        mid.next = null;

        return merge(low, high);
    }

    public Node merge(Node temp1, Node temp2){

        Node dummy = new Node(0);
        Node temp = dummy;

        while(temp1 != null && temp2 != null){
           if(temp1.val <= temp2.val){
            temp.next = temp1;
            temp1 = temp1.next;
           }else{
            temp.next = temp2;
            temp2 = temp2.next;
           }

           temp = temp.next;
        }

        temp.next = (temp1 == null) ? temp2 : temp1;

        return dummy.next;
    }

    public Node findMiddle(Node head){
        if(head == null || head.next == null) return head;

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        } 

        return slow;

    }
    
}
class Node{
    int val;
    Node next;

    public Node(int val, Node next){
        this.val = val;
        this.next = next;
    }
    public Node(int val){
        this.val = val;
        this.next = null;
    }
}

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null; 
    }

    Node(int data, Node next){
        this.data = data;
        this.next = next;
    }
}

public class linkedList {
    public static void main(String[] args) {
        
    }

    void printLinkedList(Node head){
        Node curr = head;
        while(curr != null){
            System.out.println(curr.data + "->");
        }
        System.out.println("null");
    }

    Node insertAtTail(Node head, int val){
        
        Node newNode = new Node(val);
        Node curr = head;

        if(curr == null) return newNode;

        while(curr.next != null){
            curr = curr.next;
        }

        curr.next = newNode;
        return head;

    }

    Node insertAtHead(Node head, int val){

        Node newNode = new Node(val);
        if(head == null) return newNode;

        newNode.next = head;
        return newNode;


    }

    Node insertAtIndex(Node head, int index, int val){

        Node newNode = new Node(val);
        if(index == 1){
            newNode.next = head;
            return newNode;
        }

        Node curr = head;

        for(int i = 1; i < index-1 && curr != null; i++){
            curr = curr.next;
        }

        if(curr == null) return head;

        newNode.next = curr.next;
        curr.next = newNode;

        return head;
    }

    Node deleteAtPosition(Node head, int pos) {
        if (head == null) return null;

        if (pos == 1) return head.next;

        Node curr = head;
        for (int i = 1; i < pos - 1 && curr.next != null; i++) {
          curr = curr.next;
        }

        if (curr.next == null) return head; 

        curr.next = curr.next.next; 
        return head;
    }

    Node deleteByValue(Node head, int val){
        //use of dummy node whose next is head 
        // this dummy node ensures if head has value or null

        Node dummy = new Node(0);
        dummy.next = head;

        Node curr = dummy;

        while(curr.next != null){
            if(curr.next.data == val){
                curr.next = curr.next.next;
                break;
            }
            curr = curr.next;
        }
        return dummy.next;
    }


}

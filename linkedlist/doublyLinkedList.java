public class doublyLinkedList {

    public static void main(String[] args) {
        
    }

    void printList(Node head){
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


}

class Node{
    int data;
    Node prev;
    Node next;

    Node (int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
    
    Node (int data, Node next){
        this.data = data;
        this.prev = null;
        this.next = next;
    }
}

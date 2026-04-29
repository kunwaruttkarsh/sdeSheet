public class deepCopyWithRandomPointer {
    
}
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        //Approach1 = make copylist without random 
        //save copy and original nodes in hashmap 
        //check hashmap to get random poimters and add random pointer


        //approach2
        // make copy of node and add them in original and original next
        //save random pointers 
        //change next pointers;

        if(head == null) return head;

        Node temp = head;

        while(temp != null){
            Node copyNode = new Node(temp.val);
            copyNode.next = temp.next;
            temp.next = copyNode;
            temp = temp.next.next;
        }

        temp = head;

        while(temp != null){
            temp.next.random = (temp.random != null) ? temp.random.next : null;
            temp = temp.next.next;
        }

         temp = head;
        Node newHead = head.next;
        Node copyTemp = newHead;

        while (temp != null) {
            temp.next = temp.next != null ? temp.next.next : null;
            copyTemp.next = copyTemp.next != null ? copyTemp.next.next : null;
            temp = temp.next;
            copyTemp = copyTemp.next;
        }

        return newHead;
        
    }
}
class Node{
    int val;
    Node next;
    Node random;

    Node(int val){
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
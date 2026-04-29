

public class listPartIntoK {
    
}
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] result = new ListNode[k];
        int n = 0;

        
        ListNode temp = head;
        while (temp != null) { //number of nodes 
            n++;
            temp = temp.next;
        }

        int partSize = n / k;   //each list size 
        int extraNodes = n % k;   //lists with extra 1 size   

        ListNode current = head;


        for (int i = 0; i < k; i++) {
            result[i] = current;     //saving heads of parted lists 

            int currentPartSize = partSize;
            if (extraNodes > 0) {       //determing size of list
                currentPartSize += 1;
                extraNodes--;
            }

            for (int j = 0; j < currentPartSize - 1; j++) { //iteration in parted lists 
                if (current != null) {
                    current = current.next;
                }
            }

            if (current != null) {     //last element to point null
                ListNode nextPart = current.next;
                current.next = null;
                current = nextPart;
            }
        }

        return result;
    }
}


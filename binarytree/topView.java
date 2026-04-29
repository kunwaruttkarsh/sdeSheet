import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    Node(int item) {
        data = item;
        left = right = null;
    }
}

class Pair{
    Node node;
    int hd; // horizontal distance

    Pair(Node node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}

public class topView {
     static ArrayList<Integer> topView(Node root) {
          ArrayList<Integer> result = new ArrayList<>();
            if (root == null) {
                return result;
            }
           Queue<Pair> queue = new LinkedList<>();
           Map<Integer, Integer> map = new HashMap<>();
              queue.add(new Pair(root, 0));
              while (!queue.isEmpty()) {
                 Pair current = queue.poll();
                 Node node = current.node;
                 int hd = current.hd;
    
                 // If this is the first node at this horizontal distance, add it to the map
                 if (!map.containsKey(hd)) {
                      map.put(hd, node.data);
                 }
    
                 // Add left and right children to the queue with updated horizontal distances
                 if (node.left != null) {
                      queue.add(new Pair(node.left, hd - 1));
                 }
                 if (node.right != null) {
                      queue.add(new Pair(node.right, hd + 1));
                 }

            
        
    }
            // Extract the values from the map in sorted order of horizontal distances
            for (int i = Integer.MIN_VALUE; i <= Integer.MAX_VALUE; i++) {
                if (map.containsKey(i)) {
                    result.add(map.get(i));
                }
            }
            return result;
     }

     public static void main(String[] args) {
         Node root = new Node(1);
         root.left = new Node(2);
         root.right = new Node(3);
         root.left.left = new Node(4);
         root.left.right = new Node(5);
         root.right.left = new Node(6);
         root.right.right = new Node(7);

         ArrayList<Integer> topViewResult = topView(root);
         System.out.println(topViewResult); // Output: [4, 2, 1, 3, 7]

}
}
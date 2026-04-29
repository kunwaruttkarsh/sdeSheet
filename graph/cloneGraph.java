package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class cloneGraph {
    HashMap<Node,Node> map = new HashMap<>();
    public Node clone(Node node) {
       
       if(node == null) return null;

       if(map.containsKey(node)) return map.get(node);

       Node clone = new Node(node.val);
       map.put(node,clone);

       for(Node n : node.neighbors){
        clone.neighbors.add(clone(n));
       }
       return clone;
        
    }
}


// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}


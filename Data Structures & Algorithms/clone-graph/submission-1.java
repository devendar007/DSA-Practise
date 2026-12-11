/*
Definition for a Node.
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
*/

class Solution {
    Map<Integer,Node> mp=new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null) return null;
             Node newNode=new Node(node.val,new ArrayList<>());
       for(Node it:node.neighbors){
           mp.put(newNode.val,newNode);
        if(mp.containsKey(it.val)){
          newNode.neighbors.add(mp.get(it.val));
        }
        else{
            Node n=cloneGraph(it);
            newNode.neighbors.add(n);
        }

       }

        return newNode;
    }
}
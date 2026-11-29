/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
      
    if(root == null) return "";

    StringBuilder sb = new StringBuilder();
    Queue<TreeNode> q = new LinkedList<>();
    q.add(root);

    while(!q.isEmpty()) {
        TreeNode node = q.poll();

        if(node == null) {
            sb.append("null,");
            continue;
        }

        sb.append(node.val).append(",");
        q.add(node.left);
        q.add(node.right);
    }

    sb.deleteCharAt(sb.length() - 1);
    return sb.toString();
}
    

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
   
    
    
    if(data == null || data.isEmpty()) return null;

    String arr[] = data.split(",");
    TreeNode root = new TreeNode(Integer.parseInt(arr[0]));

    Queue<TreeNode> q = new LinkedList<>();
    q.add(root);

    int i = 1;

    while(!q.isEmpty() && i < arr.length) {
        TreeNode node = q.poll();

        // Left child
        if(!arr[i].equals("null")) {
            node.left = new TreeNode(Integer.parseInt(arr[i]));
            q.add(node.left);
        }
        i++;

        // Right child
        if(i < arr.length && !arr[i].equals("null")) {
            node.right = new TreeNode(Integer.parseInt(arr[i]));
            q.add(node.right);
        }
        i++;
    }

    return root;
}





}

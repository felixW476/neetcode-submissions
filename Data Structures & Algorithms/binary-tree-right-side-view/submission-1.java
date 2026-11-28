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

class Solution {

    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();
        
        if (root == null) { // return the arraylist
            return res;
        }
            q.add(root);
        
        while(!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                if (i == 0) { // [1] 0
                            // [3,2] 1
                            // [2,5] 1
                            // [5,4] 2
                    res.add(q.peek().val);
                }
                TreeNode node = q.poll();

                if (node.right != null) {
                    q.add(node.right); 
                }

                if (node.left != null) {
                    q.add(node.left);
                }           
                
            }
        }
        return res;
    }
  
}

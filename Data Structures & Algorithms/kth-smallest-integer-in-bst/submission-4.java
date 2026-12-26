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
    ArrayList<Integer> arrlist = new ArrayList<>();

    public int kthSmallest(TreeNode root, int k) {
        kthArray(root, k);
        
        Collections.sort(arrlist);
        return arrlist.get(k - 1);

    }

    public void kthArray(TreeNode node, int k) {
        if (node == null) {
            return;
        }

        arrlist.add(node.val);
        kthArray(node.left, k);
        kthArray(node.right, k);
        
    }
}

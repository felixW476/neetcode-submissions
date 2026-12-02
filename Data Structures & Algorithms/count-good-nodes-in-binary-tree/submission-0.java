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
    private int res = 0;

    public int goodNodes(TreeNode root) {
        return auxGoodNotes(root, root.val);
    }

    public int auxGoodNotes(TreeNode node, int max) {
        if (node == null) {
            return 0;
        }

        if (node.val >= max) {
            res++;
            max = node.val;
            auxGoodNotes(node.left, max);
            auxGoodNotes(node.right, max);
        } else {
            auxGoodNotes(node.left, max);
            auxGoodNotes(node.right, max);
        }

        return res;
    }   

}

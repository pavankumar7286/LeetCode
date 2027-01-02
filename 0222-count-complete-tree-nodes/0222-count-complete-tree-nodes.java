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
    public int countNodes(TreeNode root) {
        if(root == null){
            return 0;
        }
        int right = rightHeight(root);
        int left = leftHeight(root);
        if(left == right){
            return (1 << right) - 1;
        }

        return countNodes(root.right) + countNodes(root.left) + 1;
    }
    public int rightHeight(TreeNode root){
        int h = 0;
        while(root != null){
            h++;
            root = root.right;
        }
        return h;
    }
    public int leftHeight(TreeNode root){
        int h = 0;
        while(root != null){
            h++;
            root = root.left;
        }
        return h;
    }
} 
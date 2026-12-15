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
    public boolean isValidBST(TreeNode root) {
        return valid(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public static boolean valid(TreeNode node,long minv,long maxv){
        if(node==null)return true;
        if(node.val<=minv ||node.val>=maxv)return false;
        return valid(node.left,minv,node.val) && valid(node.right,node.val,maxv);
    }
}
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
    public String check(TreeNode root){
         if(root==null){
            return "";

        }
        String str=String.valueOf(root.val);
        String left=check(root.left);
        String right=check(root.right);
        if(root.left==null && root.right==null){
            return str;
        }
        if(root.left==null){
            return str+ "()" + "(" +right + ")"; 
        }
        if(root.right==null){
            return str + "(" + left + ")";
        }
        return str + "(" +left +")" + "(" + right + ")";
    }
    public String tree2str(TreeNode root) {
       return check(root);
    }
}
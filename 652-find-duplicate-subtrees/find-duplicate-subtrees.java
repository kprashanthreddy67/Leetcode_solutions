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
    HashMap<String,Integer> hm;
        List<TreeNode> ans;
    public String check(TreeNode root){
        
        if(root==null){
            return "#";
        }
        String s=String.valueOf(root.val)+","+check(root.left)+","+check(root.right);
        hm.put(s,hm.getOrDefault(s,0)+1);
        if(hm.get(s)==2){
            ans.add(root);
        }
        return s;
    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        hm=new HashMap<>();
        ans=new ArrayList<>();
        check(root);
        return ans;
    }
}
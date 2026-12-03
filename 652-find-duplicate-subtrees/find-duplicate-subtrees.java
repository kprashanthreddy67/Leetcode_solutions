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
    public String check(TreeNode root,HashMap<String,Integer> hm,List<TreeNode> ans){
        if(root==null){
            return "#";
        }
        String s=root.val+","+check(root.left,hm,ans)+","+check(root.right,hm,ans);
        hm.put(s,hm.getOrDefault(s,0)+1);
        if(hm.get(s)==2){
            ans.add(root);
        }
        return s;

    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {

        HashMap<String,Integer> hm=new HashMap<>();
        List<TreeNode> ans=new ArrayList<>();
         check(root,hm,ans);
         return ans;
    }
}
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public void parent(TreeNode root,HashMap<TreeNode,TreeNode> parent_track){
        // TreeNode curr=root;
        if(root==null){
            return;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode curr=q.poll();
            if(curr.left!=null){
                parent_track.put(curr.left,curr);
                q.add(curr.left);
            }
            if(curr.right!=null){
                parent_track.put(curr.right,curr);
                q.add(curr.right);
            }

        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        
        if(root==null){
            return new ArrayList<>();
        }
        HashMap<TreeNode,TreeNode> parent_track=new HashMap<>();
        parent(root,parent_track);
        HashMap<TreeNode,Boolean> visited=new HashMap<>();
        Queue<TreeNode> q=new LinkedList<>();
        int cnt=0;
        q.add(target);
        visited.put(target,true);
        while(!q.isEmpty()){
            if(cnt==k){
                break;
            }
            cnt++;
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                if(curr.left!=null && visited.get(curr.left)==null){
                    q.add(curr.left);
                    visited.put(curr.left,true);
                }
                if(curr.right!=null && visited.get(curr.right)==null){
                    q.add(curr.right);
                    visited.put(curr.right,true);
                }
                if(parent_track.get(curr)!=null && visited.get(parent_track.get(curr))==null){
                    q.add(parent_track.get(curr));
                    visited.put(parent_track.get(curr),true);
                }
            }
        }
        List<Integer> ans=new ArrayList<>();
        while(!q.isEmpty()){
            TreeNode cu=q.poll();
            ans.add(cu.val);
        }
        return ans;
    }
}
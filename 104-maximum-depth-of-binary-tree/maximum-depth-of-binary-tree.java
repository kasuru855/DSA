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
    public int maxDepth(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        int cnt=0;
        if(root==null){
            return 0;
        }
        
        q.offer(root);
        while(!q.isEmpty()){

        for(int k=q.size();k>0;k--){
            TreeNode n=q.poll();
            if(n.left!=null)q.offer(n.left);
            if(n.right!=null)q.offer(n.right);

            
        }
        cnt++;
        }
return cnt;
    }
}
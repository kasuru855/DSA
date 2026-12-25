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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> a=new ArrayList<>();
        levelorder(root,a);
        return a;
        
    }
    public void levelorder(TreeNode root,List<List<Integer>> a){
        Queue<TreeNode> q=new LinkedList<>();
        if(root==null){
            return;
        }
        q.offer(root);
        while(!q.isEmpty()){
            ArrayList<Integer> row=new ArrayList<>();
            for(int k=q.size();k>0;k--){
            TreeNode n=q.poll();
            row.add(n.val);
            if(n.left!=null){
                q.offer(n.left);
              
            }
            if(n.right!=null){
                q.offer(n.right);
            }
        
        }
        a.add(row);
        }
    }
}
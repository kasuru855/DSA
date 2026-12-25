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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        if(root==null){
            return ans;
        }
        q.offer(root);
        
        Boolean flag=true;
        while(!q.isEmpty()){
            ArrayList<Integer> row=new ArrayList<>();
        for(int k=q.size();k>0;k--){
            
            TreeNode n=q.poll();
            if(flag==true)row.add(n.val);
            if(flag!=true)row.add(0,n.val);
                if(n.left!=null)q.offer(n.left);
                if(n.right!=null)q.offer(n.right);
            }
            if(flag==true){
                flag=false;
            }
            else{
                flag=true;
            }
        
        ans.add(row);
        }
       
       return ans; 
    }
    
    }

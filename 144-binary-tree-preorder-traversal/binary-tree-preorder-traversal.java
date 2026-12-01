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
class Solution 
{
      List<Integer>res=new ArrayList<>();

    void funn(TreeNode node)
    {
      
        if(node==null)
        {
            return;
        } 


        res.add(node.val);

        funn(node.left);

        funn(node.right);
    }
    public List<Integer> preorderTraversal(TreeNode root) 
    {
        funn(root);

        return res;    
    }
}
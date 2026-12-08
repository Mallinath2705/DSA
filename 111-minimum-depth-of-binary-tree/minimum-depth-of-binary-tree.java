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
    int funn(TreeNode node)
    {
         if(node==null)
        {
            return 0;
        }    

        if(node.left==null)
        {
           return 1 + funn(node.right);
        }
        else if(node.right==null)
        {
            return 1+ funn(node.left);
        }
        

        int leftmindepth=funn(node.left);
        int rightmindepth=funn(node.right);

        return 1 +Math.min(leftmindepth , rightmindepth );
    }
    
    public int minDepth(TreeNode root) 
    {
       return funn(root);
       
    }
}
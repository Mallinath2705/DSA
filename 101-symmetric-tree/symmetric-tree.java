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
    boolean funn (TreeNode left ,  TreeNode right)
    {
        if(left==null && right==null)
        {
            return true;
        }


        if(left==null || right==null)
        {
            return false;
        }

        if(left.val!=right.val)
        {
            return false;
        }

        return funn(left.left , right.right) &&
               funn(left.right , right.left);
    }
    public boolean isSymmetric(TreeNode root) 
    {
     
        return funn(root.left , root.right);
    }
}
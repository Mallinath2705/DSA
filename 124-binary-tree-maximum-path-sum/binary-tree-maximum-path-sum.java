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
    int max=Integer.MIN_VALUE;
    int funn(TreeNode node)
    {
        if(node==null)
        {
            return 0;
        }

        int leftmax=Math.max(0,funn(node.left));
        int rightmax=Math.max(0,funn(node.right));

        max=Math.max(max, leftmax+rightmax+node.val);


        return node.val+Math.max(leftmax,rightmax);

    }
    public int maxPathSum(TreeNode root) 
    {
        funn(root);
        return max;
    }
}
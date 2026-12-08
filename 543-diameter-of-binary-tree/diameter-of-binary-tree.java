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
    int res=0;
    int funn(TreeNode node )
    {
        
        if(node==null)
        {
            return 0;
        }
        int sum=0;
        int left=funn(node.left);
        int right=funn(node.right);
        sum=left+right;

        res=Math.max(res , sum );
        return Math.max(left ,right)+1;
    }
    public int diameterOfBinaryTree(TreeNode root) 
    {
            funn(root);
        return res;
    }
}
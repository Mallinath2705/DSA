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
{   Boolean state =false;
    void funn(TreeNode node , int targetSum ,int sum)
    {
       
        if(node==null)
        {
            return;
        }
        sum+=node.val;
       
        if(node.left==null && node.right==null)
        {
            if(sum==targetSum)
             {
                state=true;
             }
        }

        funn(node.left , targetSum , sum);
        funn(node.right , targetSum , sum);

        return;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) 
    {
        int sum=0;
        funn(root ,  targetSum ,sum);
        return state;
    }
}
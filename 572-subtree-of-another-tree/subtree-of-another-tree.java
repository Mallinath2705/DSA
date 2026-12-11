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
    String funn(TreeNode root)
    {
        if(root==null)
        {
            return "null";
        }
        StringBuilder sb = new StringBuilder("^"); 

        sb.append(root.val);

        sb.append(funn(root.left));

        sb.append(funn(root.right));



        return sb.toString();
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) 
    {
        String fulltree=funn(root);
        String halftree=funn(subRoot);

        return(fulltree.contains(halftree));
    }
}
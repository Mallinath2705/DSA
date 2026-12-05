/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution 
{
    TreeNode ans=null;

     void funn(TreeNode node , TreeNode p, TreeNode q )
    {
        if(node==null)
        {
            return ;
        }

        int self;
  
        if(node==p || node==q)
        {
            ans=node;
            return;
        }

        if(node.val < p.val && node.val < q.val)
        {
            funn(node.right , p , q);
        }
        else if(node.val > p.val && node.val > q.val)
        {
            funn(node.left , p ,q);
        }

        else if(node.val>p.val && node.val <q.val)
        {
            ans=node;
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) 
    {
        if(p.val<q.val)
        {
            funn(root , p , q);
        }
        else
        {
            funn(root , q , p);
        }
        return ans;    
    }
}
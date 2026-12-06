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
    public boolean findTarget(TreeNode root, int k) 
    {
       
        if(root==null)
        {
            return false;
        }
            Stack<TreeNode> asc=new Stack<>();
            Stack<TreeNode> dsc=new Stack<>();

            TreeNode curr=root;

            while(curr!=null)
            {
                asc.push(curr);
                curr=curr.left;
            }
            curr=root;

            while(curr!=null)
            {
                dsc.push(curr);
                curr=curr.right;
            }


            while(!asc.isEmpty() && !dsc.isEmpty())
            {
                TreeNode small=asc.peek();
                TreeNode big  =dsc.peek();

                if(small.val >=big.val)
                {
                    break;
                }

                int summ=small.val+big.val;

                if(summ==k)
                {
                    return true;
                }

                if(summ<k)
                {
                    small=asc.pop();

                    TreeNode rightchild=small.right;

                    while(rightchild !=null)
                    {
                        asc.push(rightchild);
                        rightchild=rightchild.left;
                    }
                }
                else
                {
                    big=dsc.pop();

                    TreeNode leftchild=big.left;

                    while(leftchild!=null)
                    {
                        dsc.push(leftchild);
                        leftchild=leftchild.right;
                    }
                }
            }
        return false;
    }
}
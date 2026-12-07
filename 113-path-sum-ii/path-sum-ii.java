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
    void funn(TreeNode node , int targetSum , List<List<Integer>>res , List<Integer>path , int sum)
    {
        if(node==null)
        {
            return; 
        }

        sum+=node.val;
        path.add(node.val);

        if(node.left==null && node.right==null)
        {
            if(sum==targetSum)
            {
                res.add(new ArrayList<>(path));
            }
        }

        funn(node.left ,targetSum , res , path , sum);
        funn(node.right ,targetSum , res , path , sum);

        path.remove(path.size()-1);
       
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) 
    {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer>path=new ArrayList<>();
        int sum=0;
       funn(root , targetSum , res , path , sum);
       return res; 
    }
}
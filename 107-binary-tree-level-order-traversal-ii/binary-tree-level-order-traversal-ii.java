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
    public List<List<Integer>> levelOrderBottom(TreeNode root) 
    {
        if(root==null)
        {
            return new ArrayList<>();
        }
        List<List<Integer>> res=new ArrayList<>();
        Stack<List<Integer>> stackk=new Stack<>();

        Queue<TreeNode>q=new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty())
        {
            int levelsize=q.size();

            List<Integer>temp=new ArrayList<>(levelsize);

            while(levelsize>0)
            {
                TreeNode t=q.peek();
                q.poll();
                temp.add(t.val);

                if(t.left!=null)
                {
                    q.offer(t.left);
                }

                if(t.right!=null)
                {
                    q.offer(t.right);
                }

                levelsize--;
            }

            stackk.push(temp);
        }

        while(!stackk.isEmpty())
        {
            res.add(stackk.pop());
        }
        
    return res;




    }
}
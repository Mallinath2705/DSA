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
    public List<List<Integer>> levelOrder(TreeNode root) 
    {
        if(root==null)
        {
            return new ArrayList<>();
        }
        List<List<Integer>>res=new ArrayList<>();

        Queue<TreeNode> q =new LinkedList<>();

        //pahila root element push kel 
        q.offer(root);


        while(!q.isEmpty())
        {
        int levelsize=q.size();
        //curr situation la aslel size ch array banavla 
        List<Integer> temp=new ArrayList<>(levelsize);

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
            res.add(temp);
        }
   

        return res;
    }
}
class Solution 
{
    HashMap<Integer, Integer> inorderhashh=new HashMap<>();
    int idx;

    TreeNode funn(int[]postorder , int low, int high)
    {
        if(low>high)
        {
            return null;
        }

        TreeNode node=new TreeNode(postorder[idx]);
        idx--;
        int id=inorderhashh.get(node.val);

         node.right=funn(postorder ,id+1 , high);
         node.left=funn(postorder , low , id-1);
    

        return node;



    }

    public TreeNode buildTree(int[] inorder, int[] postorder) 
    {
      for(int i=0;i<inorder.length;i++)
      {
        inorderhashh.put(inorder[i] , i);
      }  
      idx=postorder.length-1;
      int low=0;
      int high=inorder.length-1;
      return funn(postorder , low , high);
    }
}
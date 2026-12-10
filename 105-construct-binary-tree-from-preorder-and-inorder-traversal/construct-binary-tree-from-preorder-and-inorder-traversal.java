class Solution 
{
    HashMap<Integer, Integer> innn=new HashMap<>();
    int idxx=0;

    TreeNode funn(int[] preorder, int low , int high)
    {
            if(low>high)
            {
                return null;
            }

        TreeNode node=new TreeNode(preorder[idxx]);
        idxx++;
        int id=innn.get(node.val);
        node.left=funn(preorder ,low , id-1);
        node.right=funn(preorder, id+1, high);
        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) 
    {
     
    for(int i = 0; i < inorder.length; i++)
    {
        innn.put(inorder[i], i);
    }   
    int low=0;
    int high=inorder.length-1;
        return funn(preorder , low , high);
    }
}
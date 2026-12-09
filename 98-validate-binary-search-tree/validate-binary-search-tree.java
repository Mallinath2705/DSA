class Solution 
{
    TreeNode prev = null;

    public boolean isValidBST(TreeNode root) 
    {
        if (root == null)
        {
            return true;
        }

        // Step 1: Traverse left subtree
        if (!isValidBST(root.left))
        {
            return false;
        }

        // Step 2: Compare current node with previous node
        if (prev != null && root.val <= prev.val)
        {
            return false;
        }

        // Step 3: Update previous node
        prev = root;

        // Step 4: Traverse right subtree
        if (!isValidBST(root.right))
        {
            return false;
        }

        return true;
    }
}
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
    void funn(TreeNode node, List<List<Integer>> res, List<Integer> singlepath, int total) 
    {
        if (node == null) {
            return;
        }
        singlepath.add(node.val);

        if (node.left == null && node.right == null) {
            res.add(new ArrayList<>(singlepath));
        }

        funn(node.left, res, singlepath, total);
        funn(node.right, res, singlepath, total);

        singlepath.remove(singlepath.size() - 1);
    }

    public int sumNumbers(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> singlepath = new ArrayList<>();
        int total = 0;
        funn(root, res, singlepath, total);
        for (List<Integer> arr : res) {
            int num = 0;

            for (int digit : arr) {
                num = num * 10 + digit;
            }

            total += num;
        }
        return total;
    }
}
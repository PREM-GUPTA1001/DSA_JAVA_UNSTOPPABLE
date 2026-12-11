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
    public TreeNode insertIntoBST(TreeNode root, int val) {
// 4,2,7,1,3 --> val = 5
        // Agar root null hai, toh yahi naya node insert hoga
        if (root == null) {
            return new TreeNode(val);
        }

        // Agar value chhoti hai, toh left subtree mein jao
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        }

        // Agar value badi hai, toh right subtree mein jao
        else if (val > root.val) {
            root.right = insertIntoBST(root.right, val);
        }

        // Wahi root return karo, taaki tree ki structure bani rahe
        return root;
    }
}
   
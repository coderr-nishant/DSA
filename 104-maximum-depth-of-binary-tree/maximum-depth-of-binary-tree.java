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
    public static int depth(TreeNode root,int[] max){
        if(root==null){
            return 0;
        }
        int leftTreeDepth=depth(root.left,max);
        int rightTreeDepth=depth(root.right,max);

        return max[0]=1+Math.max(leftTreeDepth,rightTreeDepth);
    }
    public int maxDepth(TreeNode root) {
        int max[]={0};
        depth(root,max);
        return max[0];
    }
}
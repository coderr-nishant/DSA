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
    public static boolean sameTree(TreeNode p, TreeNode q,boolean ans){
        if(p==null&&q==null){
            return true;
        }else if(p==null||q==null){
            return false;
        }
        if(p.val!=q.val){
            return false;
        }
        ans=ans&&sameTree(p.left,q.left,ans);
        ans=ans&&sameTree(p.right,q.right,ans);
        return ans;


    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
         return sameTree(p,q,true);
    }
}
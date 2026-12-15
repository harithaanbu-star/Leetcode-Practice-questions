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
    public int rangeSumBST(TreeNode root, int low, int high) {
        int sum[]={0};
        dfs(root,low,high,sum);
        return sum[0];
    }
    public void dfs(TreeNode root, int low,int high , int[] sum){
        if(root ==null) return ;
        dfs(root.left,low,high,sum);
        if(root.val<=high && root.val>=low){
            sum[0]+=root.val;
        }
        dfs(root.right,low,high,sum);
    }
}
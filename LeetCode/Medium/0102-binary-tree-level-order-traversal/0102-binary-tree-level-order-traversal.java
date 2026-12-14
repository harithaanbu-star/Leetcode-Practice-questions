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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root!=null){
            q.offer(root);
           // list.add(new ArrayList<>((root.val)));
        }
        while(!q.isEmpty()){
            List<Integer> li = new ArrayList<>();
            int x=q.size();
            while(x-->0){
            TreeNode cur = q.poll();
            li.add(cur.val);
            if(cur.left!=null){
                q.offer(cur.left);
                //li.add(cur.left.val);
            }
            if(cur.right!=null){
                q.offer(cur.right);
               // li.add(cur.right.val);
            }
            
        }
        if(!li.isEmpty())
            list.add(li);}
        return list;
    }
}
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> list=new ArrayList<>();
        if(root==null){
            return list;
        }
        dfs(root,0,list);
        for(int i=1;i<list.size();i+=2){
            Collections.reverse(list.get(i));
        }
        return list;
    }
    public void dfs(TreeNode root,int level,List<List<Integer>> list){
        if(root==null){
            return;
        }
        if(level==list.size()){
            list.add(new ArrayList<>());
        }
        list.get(level).add(root.val);
        dfs(root.left,level+1,list);
        dfs(root.right,level+1,list);
    }
}
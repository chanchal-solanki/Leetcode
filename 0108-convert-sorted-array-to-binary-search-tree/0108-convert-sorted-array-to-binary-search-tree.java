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
    public TreeNode sortedArrayToBST(int[] nums) {
        return constructBST(0,nums.length-1,nums);
    }

    public TreeNode constructBST(int i,int j,int [] nums){
        if(i>j) return null;

        int mid = (i+j)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = constructBST(i,mid-1,nums);
        root.right = constructBST(mid+1,j,nums);
        return root;
    }
}
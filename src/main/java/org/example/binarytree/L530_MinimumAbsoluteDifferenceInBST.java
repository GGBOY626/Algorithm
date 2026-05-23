package org.example.binarytree;

/**
 * LeetCode 530. Minimum Absolute Difference in BST (二叉搜索树的最小绝对差)
 * https://leetcode.com/problems/minimum-absolute-difference-in-bst/
 * Difficulty: Easy
 *
 * Problem:
 * TODO: paste the problem description here
 *
 * Approach:
 * TODO: write your approach here
 *
 * Time Complexity: O(?)
 * Space Complexity: O(?)
 */
public class L530_MinimumAbsoluteDifferenceInBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public int getMinimumDifference(TreeNode root) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L530_MinimumAbsoluteDifferenceInBST solution = new L530_MinimumAbsoluteDifferenceInBST();
        // TODO: add test cases
    }
}

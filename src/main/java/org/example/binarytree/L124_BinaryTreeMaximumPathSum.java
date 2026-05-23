package org.example.binarytree;

/**
 * LeetCode 124. Binary Tree Maximum Path Sum (二叉树中的最大路径和)
 * https://leetcode.com/problems/binary-tree-maximum-path-sum/
 * Difficulty: Hard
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
public class L124_BinaryTreeMaximumPathSum {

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

    public int maxPathSum(TreeNode root) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L124_BinaryTreeMaximumPathSum solution = new L124_BinaryTreeMaximumPathSum();
        // TODO: add test cases
    }
}

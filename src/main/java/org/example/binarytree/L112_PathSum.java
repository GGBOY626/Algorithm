package org.example.binarytree;

/**
 * LeetCode 112. Path Sum (路径总和)
 * https://leetcode.com/problems/path-sum/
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
public class L112_PathSum {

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

    public boolean hasPathSum(TreeNode root, int targetSum) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L112_PathSum solution = new L112_PathSum();
        // TODO: add test cases
    }
}

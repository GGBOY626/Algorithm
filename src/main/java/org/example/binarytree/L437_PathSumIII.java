package org.example.binarytree;

/**
 * LeetCode 437. Path Sum III (路径总和 III)
 * https://leetcode.com/problems/path-sum-iii/
 * Difficulty: Medium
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
public class L437_PathSumIII {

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

    public int pathSum(TreeNode root, long targetSum) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L437_PathSumIII solution = new L437_PathSumIII();
        // TODO: add test cases
    }
}

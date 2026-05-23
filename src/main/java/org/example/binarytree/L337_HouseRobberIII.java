package org.example.binarytree;

/**
 * LeetCode 337. House Robber III (打家劫舍 III)
 * https://leetcode.com/problems/house-robber-iii/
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
public class L337_HouseRobberIII {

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

    public int rob(TreeNode root) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L337_HouseRobberIII solution = new L337_HouseRobberIII();
        // TODO: add test cases
    }
}

package org.example.binarytree;

/**
 * LeetCode 100. Same Tree (相同的树)
 * https://leetcode.com/problems/same-tree/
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
public class L100_SameTree {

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

    public boolean isSameTree(TreeNode p, TreeNode q) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L100_SameTree solution = new L100_SameTree();
        // TODO: add test cases
    }
}

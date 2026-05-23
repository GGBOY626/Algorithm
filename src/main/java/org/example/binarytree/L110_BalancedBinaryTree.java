package org.example.binarytree;

/**
 * LeetCode 110. Balanced Binary Tree (平衡二叉树)
 * https://leetcode.com/problems/balanced-binary-tree/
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
public class L110_BalancedBinaryTree {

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

    public boolean isBalanced(TreeNode root) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L110_BalancedBinaryTree solution = new L110_BalancedBinaryTree();
        // TODO: add test cases
    }
}

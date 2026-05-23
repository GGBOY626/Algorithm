package org.example.binarytree;

/**
 * LeetCode 101. Symmetric Tree (对称二叉树)
 * https://leetcode.com/problems/symmetric-tree/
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
public class L101_SymmetricTree {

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

    public boolean isSymmetric(TreeNode root) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L101_SymmetricTree solution = new L101_SymmetricTree();
        // TODO: add test cases
    }
}

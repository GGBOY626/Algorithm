package org.example.binarytree;

/**
 * LeetCode 98. Validate Binary Search Tree (验证二叉搜索树)
 * https://leetcode.com/problems/validate-binary-search-tree/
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
public class L098_ValidateBinarySearchTree {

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

    public boolean isValidBST(TreeNode root) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L098_ValidateBinarySearchTree solution = new L098_ValidateBinarySearchTree();
        // TODO: add test cases
    }
}

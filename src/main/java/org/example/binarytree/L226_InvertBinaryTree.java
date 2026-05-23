package org.example.binarytree;

/**
 * LeetCode 226. Invert Binary Tree (翻转二叉树)
 * https://leetcode.com/problems/invert-binary-tree/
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
public class L226_InvertBinaryTree {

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

    public TreeNode invertTree(TreeNode root) {
        // TODO: implement the solution
        return null;
    }

    public static void main(String[] args) {
        L226_InvertBinaryTree solution = new L226_InvertBinaryTree();
        // TODO: add test cases
    }
}

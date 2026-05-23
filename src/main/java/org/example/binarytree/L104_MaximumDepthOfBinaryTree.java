package org.example.binarytree;

/**
 * LeetCode 104. Maximum Depth of Binary Tree (二叉树的最大深度)
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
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
public class L104_MaximumDepthOfBinaryTree {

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

    public int maxDepth(TreeNode root) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L104_MaximumDepthOfBinaryTree solution = new L104_MaximumDepthOfBinaryTree();
        // TODO: add test cases
    }
}

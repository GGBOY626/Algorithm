package org.example.binarytree;

/**
 * LeetCode 543. Diameter of Binary Tree (二叉树的直径)
 * https://leetcode.com/problems/diameter-of-binary-tree/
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
public class L543_DiameterOfBinaryTree {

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

    public int diameterOfBinaryTree(TreeNode root) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L543_DiameterOfBinaryTree solution = new L543_DiameterOfBinaryTree();
        // TODO: add test cases
    }
}

package org.example.binarytree;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 94. Binary Tree Inorder Traversal (二叉树的中序遍历)
 * https://leetcode.com/problems/binary-tree-inorder-traversal/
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
public class L094_BinaryTreeInorderTraversal {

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

    public List<Integer> inorderTraversal(TreeNode root) {
        // TODO: implement the solution
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        L094_BinaryTreeInorderTraversal solution = new L094_BinaryTreeInorderTraversal();
        // TODO: add test cases
    }
}

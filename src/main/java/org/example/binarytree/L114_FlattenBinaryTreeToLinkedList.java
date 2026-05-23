package org.example.binarytree;

/**
 * LeetCode 114. Flatten Binary Tree to Linked List (二叉树展开为链表)
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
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
public class L114_FlattenBinaryTreeToLinkedList {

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

    public void flatten(TreeNode root) {
        // TODO: implement the solution
    }

    public static void main(String[] args) {
        L114_FlattenBinaryTreeToLinkedList solution = new L114_FlattenBinaryTreeToLinkedList();
        // TODO: add test cases
    }
}

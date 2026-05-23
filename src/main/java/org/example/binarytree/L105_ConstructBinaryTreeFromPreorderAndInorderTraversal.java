package org.example.binarytree;

/**
 * LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal (从前序与中序遍历序列构造二叉树)
 * https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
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
public class L105_ConstructBinaryTreeFromPreorderAndInorderTraversal {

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

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO: implement the solution
        return null;
    }

    public static void main(String[] args) {
        L105_ConstructBinaryTreeFromPreorderAndInorderTraversal solution =
                new L105_ConstructBinaryTreeFromPreorderAndInorderTraversal();
        // TODO: add test cases
    }
}

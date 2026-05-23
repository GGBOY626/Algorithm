package org.example.binarytree;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 102. Binary Tree Level Order Traversal (二叉树的层序遍历)
 * https://leetcode.com/problems/binary-tree-level-order-traversal/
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
public class L102_BinaryTreeLevelOrderTraversal {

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

    public List<List<Integer>> levelOrder(TreeNode root) {
        // TODO: implement the solution
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        L102_BinaryTreeLevelOrderTraversal solution = new L102_BinaryTreeLevelOrderTraversal();
        // TODO: add test cases
    }
}

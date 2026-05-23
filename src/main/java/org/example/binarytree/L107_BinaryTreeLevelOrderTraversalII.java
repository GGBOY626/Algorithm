package org.example.binarytree;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 107. Binary Tree Level Order Traversal II (二叉树的层序遍历 II)
 * https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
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
public class L107_BinaryTreeLevelOrderTraversalII {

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

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        // TODO: implement the solution
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        L107_BinaryTreeLevelOrderTraversalII solution = new L107_BinaryTreeLevelOrderTraversalII();
        // TODO: add test cases
    }
}

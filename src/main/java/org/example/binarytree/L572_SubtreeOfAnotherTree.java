package org.example.binarytree;

/**
 * LeetCode 572. Subtree of Another Tree (另一棵树的子树)
 * https://leetcode.com/problems/subtree-of-another-tree/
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
public class L572_SubtreeOfAnotherTree {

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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // TODO: implement the solution
        return false;
    }

    public static void main(String[] args) {
        L572_SubtreeOfAnotherTree solution = new L572_SubtreeOfAnotherTree();
        // TODO: add test cases
    }
}

package org.example.binarytree;

/**
 * LeetCode 230. Kth Smallest Element in a BST (二叉搜索树中第K小的元素)
 * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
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
public class L230_KthSmallestElementInABST {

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

    public int kthSmallest(TreeNode root, int k) {
        // TODO: implement the solution
        return 0;
    }

    public static void main(String[] args) {
        L230_KthSmallestElementInABST solution = new L230_KthSmallestElementInABST();
        // TODO: add test cases
    }
}

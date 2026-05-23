package org.example.binarytree;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 637. Average of Levels in Binary Tree (二叉树的层平均值)
 * https://leetcode.com/problems/average-of-levels-in-binary-tree/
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
public class L637_AverageOfLevelsInBinaryTree {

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

    public List<Double> averageOfLevels(TreeNode root) {
        // TODO: implement the solution
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        L637_AverageOfLevelsInBinaryTree solution = new L637_AverageOfLevelsInBinaryTree();
        // TODO: add test cases
    }
}

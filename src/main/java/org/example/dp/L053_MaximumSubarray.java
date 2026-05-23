package org.example.dp;

/**
 * LeetCode 53. Maximum Subarray (最大子数组和)
 * https://leetcode.com/problems/maximum-subarray/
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
public class L053_MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int current = nums[0];
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i],current+nums[i]);
            max = Math.max(current,max);
        }
        return max;
    }

    public static void main(String[] args) {
        L053_MaximumSubarray solution = new L053_MaximumSubarray();
        // TODO: add test cases
    }
}

package org.example.normalarray;

/**
 * LeetCode 238. Product of Array Except Self (除自身以外数组的乘积)
 * https://leetcode.com/problems/product-of-array-except-self/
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
public class L238_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int[] left = new int[nums.length];
        left[0] = 1;
        int res = 1;
        for (int i = 1; i < nums.length; i++) {
            res *= nums[i-1];
            left[i] =  res;
        }

        int right_res = 1;
        int n = nums.length-1;
        for (int i = n-1; i >= 0; i--) {
            right_res *= nums[i+1];
            left[i]*= right_res;
        }
        return left;
    }

    public static void main(String[] args) {
        L238_ProductOfArrayExceptSelf solution = new L238_ProductOfArrayExceptSelf();
        // TODO: add test cases
    }
}

package org.example.normalarray;

/**
 * LeetCode 2239. Find Closest Number to Zero (找到最接近 0 的数字)
 * https://leetcode.com/problems/find-closest-number-to-zero/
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
public class L2239_FindClosestNumberToZero {

    public int findClosestNumber(int[] nums) {
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if(Math.abs(nums[i])<Math.abs(ans)){
                ans = nums[i];
            }else if(Math.abs(nums[i])==Math.abs(ans)){
                ans = Math.max(nums[i],ans);
            }

        }
        return ans;
    }

    public static void main(String[] args) {
        L2239_FindClosestNumberToZero solution = new L2239_FindClosestNumberToZero();
        // TODO: add test cases
    }
}

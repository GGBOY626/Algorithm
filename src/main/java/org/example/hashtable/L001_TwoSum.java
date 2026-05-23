package org.example.hashtable;

import java.util.HashMap;
import java.util.Hashtable;

/**
 * LeetCode 1. Two Sum (两数之和)
 * https://leetcode.com/problems/two-sum/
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
public class L001_TwoSum {

    public int[] twoSum(int[] nums, int target) {
        // TODO: implement the solution
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int  res = target - nums[i];
            if(map.containsKey(res)){
                return new int[]{map.get(res),i};
            }
            map.put(nums[i],i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        L001_TwoSum solution = new L001_TwoSum();
        // TODO: add test cases
    }
}

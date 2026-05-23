package org.example.doublepointer;

import java.util.HashMap;

/**
 * LeetCode 167. Two Sum II - Input Array Is Sorted (两数之和 II - 输入有序数组)
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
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
public class L167_TwoSumII {

    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // TODO: implement the solution
        for (int i = 0; i < numbers.length; i++) {
            int res = target- numbers[i];
            if(map.containsKey(res)){
                return new int[]{map.get(res)+1,i+1};
            }
            map.put(numbers[i],i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        L167_TwoSumII solution = new L167_TwoSumII();
        // TODO: add test cases
    }
}

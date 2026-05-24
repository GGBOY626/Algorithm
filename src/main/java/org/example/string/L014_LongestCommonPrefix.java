package org.example.string;

import java.util.HashMap;

/**
 * LeetCode 14. Longest Common Prefix (最长公共前缀)
 * https://leetcode.com/problems/longest-common-prefix/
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
public class L014_LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if(i == strs[j].length() || c != strs[j].charAt(i) ){
                    return strs[0].substring(0,i);
                }
            }
        }
        return strs[0];
    }

    public static void main(String[] args) {
        L014_LongestCommonPrefix solution = new L014_LongestCommonPrefix();
        // TODO: add test cases
    }
}

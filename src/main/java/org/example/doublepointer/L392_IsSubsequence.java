package org.example.doublepointer;

/**
 * LeetCode 392. Is Subsequence (判断子序列)
 * https://leetcode.com/problems/is-subsequence/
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
public class L392_IsSubsequence {

    public boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }
        return i==s.length();
    }

    public static void main(String[] args) {
        L392_IsSubsequence solution = new L392_IsSubsequence();
        // TODO: add test cases
    }
}

package org.example.string;

/**
 * LeetCode 1768. Merge Strings Alternately (交替合并字符串)
 * https://leetcode.com/problems/merge-strings-alternately/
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
public class L1768_MergeStringsAlternately {

    public String mergeAlternately(String word1, String word2) {
        int i = 0;
        int j = 0;
        StringBuilder sb = new StringBuilder();
        while(i<word1.length() && j < word2.length()){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(j));
            i++;
            j++;
        }
        while(i<word1.length()){
            sb.append(word1.charAt(i));
            i++;
        }
        while(j<word2.length()){
            sb.append(word2.charAt(j));
            j++;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        L1768_MergeStringsAlternately solution = new L1768_MergeStringsAlternately();
        // TODO: add test cases
    }
}

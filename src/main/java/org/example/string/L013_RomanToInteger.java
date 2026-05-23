package org.example.string;

import java.util.HashMap;

/**
 * LeetCode 13. Roman to Integer (罗马数字转整数)
 * https://leetcode.com/problems/roman-to-integer/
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
public class L013_RomanToInteger {

    public int romanToInt(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int cur = map.get(s.charAt(i));
            if(i<s.length()-1){
                int next = map.get(s.charAt(i+1));
                if(cur<next){
                    sum -= cur;
                }else{
                    sum += cur;
                }
            }else{
                sum += cur;
            }

        }
        return sum;
    }

    public static void main(String[] args) {
        L013_RomanToInteger solution = new L013_RomanToInteger();
        // TODO: add test cases
    }
}

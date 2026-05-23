package org.example.doublepointer;

/**
 * LeetCode 11. Container With Most Water (盛最多水的容器)
 * https://leetcode.com/problems/container-with-most-water/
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
public class L011_ContainerWithMostWater {

    public int maxArea(int[] height) {
        int left= 0;
        int right = height.length-1;
        int max = 0;
        while(left<right){
            int width = right-left;
            int h = Math.min(height[left],height[right]);
            int area = width*h;
            max = Math.max(area,max);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        L011_ContainerWithMostWater solution = new L011_ContainerWithMostWater();
        // TODO: add test cases
    }
}

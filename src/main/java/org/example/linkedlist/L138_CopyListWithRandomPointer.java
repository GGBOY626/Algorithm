package org.example.linkedlist;

/**
 * LeetCode 138. Copy List with Random Pointer (随机链表的复制)
 * https://leetcode.com/problems/copy-list-with-random-pointer/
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
public class L138_CopyListWithRandomPointer {

    public static class Node {
        int val;
        Node next;
        Node random;
        public Node(int val) { this.val = val; this.next = null; this.random = null; }
    }

    public Node copyRandomList(Node head) {
        // TODO: implement the solution
        return null;
    }

    public static void main(String[] args) {
        L138_CopyListWithRandomPointer solution = new L138_CopyListWithRandomPointer();
        // TODO: add test cases
    }
}

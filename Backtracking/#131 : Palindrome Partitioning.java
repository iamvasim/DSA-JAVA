/*
LeetCode 131 : Palindrome Partitioning

Question Link:
https://leetcode.com/problems/palindrome-partitioning/

Topic: Backtracking, Recursion, String, Two Pointer

Approach:

1. Start backtracking from index 0 with an empty list.
2. If the current index reaches the end of the string,
   add a copy of the current partition to the result.
3. Iterate from the current index to the end of the string
   to generate all possible substrings.
4. Check whether the current substring is a palindrome
   using the two-pointer approach.
5. If the substring is a palindrome, add it to the
   current partition (Choose).
6. Recursively explore the remaining string (Explore).
7. Remove the last added substring to explore other
   possible partitions (Backtrack / Unchoose).
8. Return all valid palindrome partitions.

Time Complexity: O(n * 2^n)
Space Complexity: O(n) auxiliary space, excluding the result.

Where:
n = Length of the string
*/

import java.util.*;

class Solution {

    int n;

    // Check whether a substring is a palindrome
    boolean isPalindrome(String s, int i, int j) {

        while (i <= j) {

            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    void backtrack(String s, int idx,
                   List<List<String>> result, List<String> curr) {

        // Base case: Entire string has been partitioned
        if (idx == n) {

            result.add(new ArrayList<>(curr));

            return;
        }

        // Explore all possible substrings
        for (int i = idx; i < n; i++) {

            // Check if the current substring is a palindrome
            if (isPalindrome(s, idx, i)) {

                // Choose
                curr.add(s.substring(idx, i + 1));

                // Explore
                backtrack(s, i + 1, result, curr);

                // Backtrack / Unchoose
                curr.remove(curr.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {

        n = s.length();

        // Stores all valid palindrome partitions
        List<List<String>> result = new ArrayList<>();

        // Stores the current partition
        List<String> curr = new ArrayList<>();

        // Start backtracking from index 0
        backtrack(s, 0, result, curr);

        return result;
    }
}

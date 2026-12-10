/*
LeetCode 491 : Non-decreasing Subsequences

Question Link:
https://leetcode.com/problems/non-decreasing-subsequences/

Topic: Backtracking, Recursion, Array, HashSet

Approach:

1. Start backtracking with an empty subsequence.
2. If the current subsequence contains at least two elements,
   add a copy of it to the result list.
3. Create a HashSet at each recursion level to avoid
   generating duplicate subsequences.
4. Traverse the array starting from the current index.
5. Choose the current element only if:
   - The current subsequence is empty, or the element is
     greater than or equal to the last selected element.
   - The element has not already been used at this level.
6. Add the selected element to the current subsequence (Choose).
7. Recursively explore the remaining elements (Explore).
8. Remove the last selected element (Backtrack / Unchoose).
9. Return all unique non-decreasing subsequences.

Time Complexity: O(n * 2^n)
Space Complexity: O(n) auxiliary space, excluding the result.

Where:
n = Number of elements in the array

The HashSet contains at most 201 distinct values because
nums[i] is in the range [-100, 100].
*/

import java.util.*;

class Solution {

    int n;

    void backtrack(int[] nums, int idx,
                   List<List<Integer>> result, List<Integer> curr) {

        // Add valid subsequences containing at least two elements
        if (curr.size() >= 2) {
            result.add(new ArrayList<>(curr));
        }

        // Avoid duplicate elements at the same recursion level
        HashSet<Integer> st = new HashSet<>();

        for (int i = idx; i < n; i++) {

            // Check non-decreasing order and avoid duplicates
            if ((curr.isEmpty() ||
                 nums[i] >= curr.get(curr.size() - 1)) &&
                 !st.contains(nums[i])) {

                // Mark the value as used at this recursion level
                st.add(nums[i]);

                // Choose
                curr.add(nums[i]);

                // Explore
                backtrack(nums, i + 1, result, curr);

                // Backtrack / Unchoose
                curr.remove(curr.size() - 1);
            }
        }
    }

    public List<List<Integer>> findSubsequences(int[] nums) {

        n = nums.length;

        // Stores all valid subsequences
        List<List<Integer>> result = new ArrayList<>();

        // Stores the current subsequence
        List<Integer> curr = new ArrayList<>();

        // Start backtracking
        backtrack(nums, 0, result, curr);

        return result;
    }
}

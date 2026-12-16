/*
LeetCode 39 : Combination Sum

Question Link:
https://leetcode.com/problems/combination-sum/

Topic: Backtracking, Recursion, Array, Take / Not Take

Approach:

1. Start backtracking from index 0 with sum = 0
   and an empty list.
2. If the current sum equals the target, add a copy
   of the current combination to the answer.
3. If the index reaches the end of the array or the
   current sum exceeds the target, return.
4. For every element, we have two choices:

   Choice 1: Take the current element.
   - Add the current element to the list.
   - Increase the current sum.
   - Recursively call with the same index because
     an element can be selected unlimited times.
   - Remove the last selected element (Backtracking).

   Choice 2: Do not take the current element.
   - Move to the next index without changing the sum.

5. Repeat this process to explore all possible combinations.
6. Return all unique combinations whose sum equals the target.

Time Complexity: O(2^(n + d) + C * d)
Space Complexity: O(n + d), excluding the output.

Where:
n = Number of candidates
d = target / minimum candidate value (rounded down)
C = Number of valid combinations

The maximum recursion depth is O(n + d) because
we either select an element or move to the next index.
*/

import java.util.*;

class Solution {

    static void solve(int[] nums, List<List<Integer>> ans,
                      List<Integer> list, int sum, int i, int target) {

        // Base case: Target sum is achieved
        if (sum == target) {

            ans.add(new ArrayList<>(list));

            return;
        }

        // Stop if all elements are processed or sum exceeds target
        if (i == nums.length || sum > target) {
            return;
        }

        // Choice 1: Take the current element (Choose)
        list.add(nums[i]);

        // Explore with the same index for unlimited selection
        solve(nums, ans, list, sum + nums[i], i, target);

        // Backtrack / Unchoose
        list.remove(list.size() - 1);

        // Choice 2: Do not take the current element
        solve(nums, ans, list, sum, i + 1, target);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        // Stores the current combination
        List<Integer> list = new ArrayList<>();

        // Stores all valid combinations
        List<List<Integer>> ans = new ArrayList<>();

        // Start backtracking from index 0 with sum = 0
        solve(candidates, ans, list, 0, 0, target);

        return ans;
    }
}

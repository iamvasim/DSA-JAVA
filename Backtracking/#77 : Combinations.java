/*
LeetCode 77 : Combinations

Question Link:
https://leetcode.com/problems/combinations/

Topic: Backtracking, Recursion, Take / Not Take

Approach:

1. Start backtracking from number 1 with an empty list.
2. If k becomes 0, the required number of elements
   has been selected. Add a copy of the list to the answer.
3. If start exceeds n, return.
4. For every number, we have two choices:

   Choice 1: Take the current number.
   - Add the current number to the list.
   - Recursively call with start + 1 and k - 1.
   - Remove the last selected number (Backtracking).

   Choice 2: Do not take the current number.
   - Recursively call with start + 1 and unchanged k.

5. Repeat this process to explore all possible combinations.
6. Return all unique combinations containing exactly k numbers.

Time Complexity: O(2^n + k * C(n, k))
Space Complexity: O(n + k), excluding the output.

Where:
n = Total number of available numbers
k = Number of elements required in each combination
C(n, k) = Total number of valid combinations
*/

import java.util.*;

class Solution {

    static void solve(List<List<Integer>> ans,
                      List<Integer> list,
                      int start, int n, int k) {

        // Base case: Required number of elements selected
        if (k == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        // Stop if all numbers have been processed
        if (start > n) {
            return;
        }

        // Choice 1: Include the current number (Choose)
        list.add(start);

        // Explore with the next number and decrease k
        solve(ans, list, start + 1, n, k - 1);

        // Backtrack / Unchoose
        list.remove(list.size() - 1);

        // Choice 2: Exclude the current number
        solve(ans, list, start + 1, n, k);
    }

    public List<List<Integer>> combine(int n, int k) {

        // Stores the current combination
        List<Integer> list = new ArrayList<>();

        // Stores all valid combinations
        List<List<Integer>> ans = new ArrayList<>();

        // Start backtracking from number 1
        solve(ans, list, 1, n, k);

        return ans;
    }
}

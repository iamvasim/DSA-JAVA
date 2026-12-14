/*
LeetCode 1601 : Maximum Number of Achievable Transfer Requests

Question Link:
https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/

Topic: Backtracking, Recursion, Array, Take / Not Take

Approach:

1. Create a resultant array of size n to track the net
   change in the number of employees in each building.
2. Start backtracking from the first request with count = 0.
3. For every request, we have two choices:

   Choice 1: Take the current request.
   - Decrease the employee count of the source building.
   - Increase the employee count of the destination building.
   - Recursively explore the next request with count + 1.
   - Undo the changes (Backtracking).

   Choice 2: Do not take the current request.
   - Recursively explore the next request without changing
     the count or resultant array.

4. When all requests have been processed, check whether
   every building has a net change of zero.
5. If all buildings are balanced, update the maximum
   number of achievable requests.
6. Return the maximum number of achievable requests.

Time Complexity: O(n * 2^m)
Space Complexity: O(n + m)

Where:
n = Number of buildings
m = Number of transfer requests

Each request has two choices (Take / Not Take), generating
2^m possible subsets. Checking whether all buildings are
balanced takes O(n) time for each complete subset.
*/

class Solution {

    int m;

    // Stores the maximum number of achievable requests
    int result = 0;

    void solve(int idx, int count,
               int[] resultant, int[][] requests) {

        // Base case: All requests have been processed
        if (idx >= m) {

            boolean allzero = true;

            // Check whether all buildings are balanced
            for (int x : resultant) {

                if (x != 0) {
                    allzero = false;
                    break;
                }
            }

            // Update result if all buildings are balanced
            if (allzero) {
                result = Math.max(result, count);
            }

            return;
        }

        // Source and destination buildings
        int from = requests[idx][0];
        int to = requests[idx][1];

        // Choice 1: Take the current request (Choose)
        resultant[from]--;
        resultant[to]++;

        // Explore with the current request included
        solve(idx + 1, count + 1, resultant, requests);

        // Backtrack / Unchoose
        resultant[from]++;
        resultant[to]--;

        // Choice 2: Do not take the current request
        solve(idx + 1, count, resultant, requests);
    }

    public int maximumRequests(int n, int[][] requests) {

        m = requests.length;

        // Reset result
        result = 0;

        // Stores the net employee change in each building
        int[] resultant = new int[n];

        // Start backtracking
        solve(0, 0, resultant, requests);

        return result;
    }
}

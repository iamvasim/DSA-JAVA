/*
LeetCode 980 : Unique Paths III

Question Link:
https://leetcode.com/problems/unique-paths-iii/

Topic: Backtracking, DFS, Matrix, Recursion

Approach:

1. Traverse the grid to find the starting cell and count
   all empty cells.
2. Include the starting cell in the nonObstacles count.
3. Start backtracking from the starting cell with count = 0.
4. If the current cell is out of bounds, an obstacle,
   or already visited, return.
5. If the ending cell is reached, check whether all
   required cells have been visited.
6. If count == nonObstacles, increment the result.
7. Mark the current cell as visited using -1 (Choose).
8. Recursively explore all four possible directions (Explore).
9. Restore the original cell value (Backtrack / Unchoose).
10. Return the total number of valid paths.

Time Complexity: O(3^(m * n))
Space Complexity: O(m * n)

Where:
m = Number of rows
n = Number of columns
*/

class Solution {

    int m, n;
    int nonObstacles;
    int result;

    // Four possible directions: Down, Right, Up, Left
    int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    void backtrack(int[][] grid, int count, int i, int j) {

        // Check boundaries, obstacles and visited cells
        if (i < 0 || i >= m || j < 0 || j >= n ||
            grid[i][j] == -1) {

            return;
        }

        // Check if the ending cell is reached
        if (grid[i][j] == 2) {

            // Check whether all required cells are visited
            if (count == nonObstacles) {
                result++;
            }

            return;
        }

        // Store the original cell value
        int temp = grid[i][j];

        // Mark current cell as visited (Choose)
        grid[i][j] = -1;

        // Explore all four directions (Explore)
        for (int[] dir : directions) {

            int newI = i + dir[0];
            int newJ = j + dir[1];

            backtrack(grid, count + 1, newI, newJ);
        }

        // Restore original cell value (Backtrack / Unchoose)
        grid[i][j] = temp;
    }

    public int uniquePathsIII(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        nonObstacles = 0;
        result = 0;

        int start_x = 0;
        int start_y = 0;

        // Find starting cell and count empty cells
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Count empty cells
                if (grid[i][j] == 0) {
                    nonObstacles++;
                }

                // Store starting cell coordinates
                if (grid[i][j] == 1) {
                    start_x = i;
                    start_y = j;
                }
            }
        }

        // Include the starting cell
        nonObstacles += 1;

        int count = 0;

        // Start backtracking from the starting cell
        backtrack(grid, count, start_x, start_y);

        return result;
    }
}

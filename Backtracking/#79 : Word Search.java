/*
LeetCode 79 : Word Search

Question Link:
https://leetcode.com/problems/word-search/

Topic: Backtracking, DFS, Matrix, Recursion

Approach:

1. Traverse every cell of the board using nested loops.
2. If the current cell matches the first character of the word,
   start the recursive search from that cell.
3. If all characters of the word are matched, return true.
4. If the current cell is out of bounds or does not match
   the required character, return false.
5. Store the current character and mark the cell as visited
   using '$' to avoid visiting the same cell again.
6. Explore all four possible directions:
   Down, Right, Up and Left.
7. Restore the original character after exploring the path
   (Backtracking).
8. If any path successfully forms the word, return true.
9. If no valid path exists, return false.

Time Complexity: O(m * n * 3^L)
Space Complexity: O(L)

Where:
m = Number of rows
n = Number of columns
L = Length of the word
*/

class Solution {

    int m, n, l;

    // Four possible directions: Down, Right, Up, Left
    int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public boolean exist(char[][] board, String word) {

        m = board.length;
        n = board[0].length;
        l = word.length();

        // Word cannot be formed if there are not enough cells
        if (m * n < l) {
            return false;
        }

        // Traverse every cell of the board
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Start searching if the first character matches
                if (board[i][j] == word.charAt(0) &&
                    find(i, j, board, word, 0)) {

                    return true;
                }
            }
        }

        return false;
    }

    boolean find(int i, int j, char[][] board, String word, int idx) {

        // Base case: All characters are matched
        if (idx >= l) {
            return true;
        }

        // Check boundaries and character mismatch
        if (i < 0 || i >= m || j < 0 || j >= n ||
            board[i][j] != word.charAt(idx)) {

            return false;
        }

        // Store the original character
        char temp = board[i][j];

        // Mark the current cell as visited (Choose)
        board[i][j] = '$';

        // Explore all four directions
        for (int[] dir : directions) {

            int ni = i + dir[0];
            int nj = j + dir[1];

            // Recursively search for the next character (Explore)
            if (find(ni, nj, board, word, idx + 1)) {

                // Restore the cell before returning
                board[i][j] = temp;

                return true;
            }
        }

        // Restore the original character (Backtrack / Unchoose)
        board[i][j] = temp;

        return false;
    }
}

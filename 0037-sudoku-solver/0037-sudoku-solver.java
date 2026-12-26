
class Solution {

    public void solveSudoku(char[][] board) {
        int row = 0;
        int col = 0;

        solve(board, row, col);
    }

    public boolean solve(char[][] board, int row, int col) {

        // Base case: all rows completed
        if (row == 9) {
            return true;
        }

        // Calculate next cell
        int nextRow = row;
        int nextCol = col + 1;

        if (col + 1 == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }

        // If cell is already filled, move to next cell
        if (board[row][col] != '.') {
            return solve(board, nextRow, nextCol);
        }

        // Try digits from 1 to 9
        for (int digit = 1; digit <= 9; digit++) {

            if (isSafe(board, row, col, (char)(digit + '0'))) {

                board[row][col] = (char)(digit + '0');

                if (solve(board, nextRow, nextCol)) {
                    return true;
                }

                // Backtracking
                board[row][col] = '.';
            }
        }

        return false;
    }

    public boolean isSafe(char[][] board, int row, int col, char digit) {

        // Check row and column
        for (int i = 0; i < 9; i++) {

            if (board[i][col] == digit) {
                return false;
            }

            if (board[row][i] == digit) {
                return false;
            }
        }

        // Find starting row and column of 3x3 grid
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;

        // Check 3x3 subgrid
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {

                if (board[i][j] == digit) {
                    return false;
                }
            }
        }

        return true;
    }
}

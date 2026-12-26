
class Solution {
    public int totalNQueens(int n) {

        int[][] board = new int[n][n];

        return solve(board, 0);
    }

    public int solve(int[][] board, int row) {

        // Base case: all queens have been placed
        if (row == board.length) {
            return 1;
        }

        int count = 0;

        // Try placing queen in every column
        for (int col = 0; col < board.length; col++) {

            if (isSafe(board, row, col)) {

                board[row][col] = 8;

                count += solve(board, row + 1);

                // Backtracking
                board[row][col] = 0;
            }
        }

        return count;
    }

    public boolean isSafe(int[][] board, int row, int col) {

        // Check vertically upwards
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 8) {
                return false;
            }
        }

        // Check left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 8) {
                return false;
            }
        }

        // Check right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < board.length; i--, j++) {

            if (board[i][j] == 8) {
                return false;
            }
        }

        return true;
    }
}

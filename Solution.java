class Solution {
    public void solveSudoku(char[][] board) {
             solve(board);
    }

    private boolean solve(char[][] board) {
        // Traverse the board to find an empty cell
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') {
                    // Try placing each number from '1' to '9' in the empty cell
                    for (char num = '1'; num <= '9'; num++) {
                        if (isValid(board, row, col, num)) {
                            // Place the number and proceed with the solution
                            board[row][col] = num;
                            if (solve(board)) {
                                return true;  // Solution found
                            }
                            // Backtrack if placing `num` did not lead to a solution
                            board[row][col] = '.';
                        }
                    }
                    // Return false if no number (1 to 9) can fit in the empty cell
                    return false;
                }
            }
        }
        return true;  // Solution completed
    }

    private boolean isValid(char[][] board, int row, int col, char num) {
        // Check the row and column for duplicates
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num || board[i][col] == num) {
                return false;
            }
        }
        // Check the 3x3 sub-box for duplicates
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == num) {
                    return false;
                }
            }
        }
        return true;
    }
}
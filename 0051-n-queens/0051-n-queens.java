class Solution {

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        // Chessboard ko '.' se initialize karenge
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, ans, n);

        return ans;
    }

    void solve(int row, char[][] board,
               List<List<String>> ans, int n) {

        // Saari rows mein queen place ho gayi
        if (row == n) {

            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        // Current row ke har column ko try karenge
        for (int col = 0; col < n; col++) {

            if (isSafe(row, col, board, n)) {

                // Queen place karo
                board[row][col] = 'Q';

                // Next row mein queen place karne jao
                solve(row + 1, board, ans, n);

                // Backtracking: queen hatao aur next column try karo
                board[row][col] = '.';
            }
        }
    }

    boolean isSafe(int row, int col, char[][] board, int n) {

        // Same column mein upar check karo
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Upper-left diagonal check karo
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Upper-right diagonal check karo
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < n; i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }
}
package com.beelive.problems.arrays.graph;

public class WordSearch {


    public static boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Start DFS whenever we match the first character
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, String word, int r, int c, int index) {
        // Base case: all characters matched
        if (index == word.length()) {
            return true;
        }

        // Boundary and character mismatch check
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != word.charAt(index)) {
            return false;
        }

        // Save current character and mark cell as visited
        char temp = board[r][c];
        board[r][c] = '#';

        // Explore all 4 adjacent directions
        boolean found = dfs(board, word, r + 1, c, index + 1) ||
                dfs(board, word, r - 1, c, index + 1) ||
                dfs(board, word, r, c + 1, index + 1) ||
                dfs(board, word, r, c - 1, index + 1);

        // Backtrack: restore the original character
        board[r][c] = temp;

        return found;
    }

    public static void main(String[] args) {
       char[][] board = {
               {'A','B','C','E'},
               {'S','F','C','S'},
               {'A','D','E','E'}};
       String word = "ABCCED";
        System.out.println(exist(board, word));

    }
}

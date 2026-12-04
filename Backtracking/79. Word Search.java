    //Problem
    
    /*Given an m x n grid of characters board and a string word, return true if word exists in the grid.
    
    The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.
    
     
    
    Example 1:
    
    
    Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
    Output: true
    Example 2:
    
    
    Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
    Output: true
    Example 3:
    
    
    Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
    Output: false
     
    
    Constraints:
    
    m == board.length
    n = board[i].length
    1 <= m, n <= 6
    1 <= word.length <= 15
    board and word consists of only lowercase and uppercase English letters.
     
    
    Follow up: Could you use search pruning to make your solution faster with a larger board?*/

//Solution

class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(solve(0, i, j, board, word)) return true;
            }
        }

        return false;
    }

    public boolean solve(int idx, int i, int j,char[][] board, String word){
        if(idx == word.length()){
            return true;
        }

        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length || word.charAt(idx) != board[i][j]){
            return false;
        }

        board[i][j] = '.';
        boolean w = solve(idx + 1, i - 1, j, board, word);
        boolean x = solve(idx + 1, i, j + 1, board, word);
        boolean y = solve(idx + 1, i + 1, j, board, word);
        boolean z = solve(idx + 1, i , j - 1, board, word);
        board[i][j] = word.charAt(idx);

        return w || x || y || z;
    }
}

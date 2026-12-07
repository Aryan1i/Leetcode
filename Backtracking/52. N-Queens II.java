//Problem
    
    /*The n-queens puzzle is the problem of placing n queens on an n x n chessboard such that no two queens attack each other.
    
    Given an integer n, return the number of distinct solutions to the n-queens puzzle.
    
     
    
    Example 1:
    
    
    Input: n = 4
    Output: 2
    Explanation: There are two distinct solutions to the 4-queens puzzle as shown.
    Example 2:
    
    Input: n = 1
    Output: 1
     
    
    Constraints:
    
    1 <= n <= 9*/

//Solution

class Solution {

    int ans = 0;
    public int totalNQueens(int n) {
        char[][] mat = new char[n][n];

        for(int i = 0; i < n; i++){
            Arrays.fill(mat[i], '.');
        }

        solve(0, n, mat);

        return ans;
    }

    public void solve(int i, int n, char[][] mat){
        if(i == n){
            ans++;
        }
        for(int j = 0; j < n; j++){
            if(valid(i, j, n, mat)){
                mat[i][j] = 'Q';
                solve(i + 1, n, mat);
                mat[i][j] = '.';
            }
        }
    }

    public boolean valid(int i, int j,int n, char[][] mat){
        for(int k = 0; k < i; k++){
            if(mat[k][j] == 'Q') return false;
        }

        int x = i;
        int y = j;

        while(x >= 0 && y >= 0){
            if(mat[x][y] == 'Q') return false;
            x--;
            y--;
        }

        x = i;
        y = j;

        while(x >= 0 && y < n ){
            if(mat[x][y] == 'Q') return false;
            x--;
            y++;
        }

        return true;
    }
}

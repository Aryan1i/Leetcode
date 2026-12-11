    //Problem
    
    /*
    Topics
    premium lock icon
    Companies
    Hint
    Given an m x n board of characters and a list of strings words, return all words on the board.
    
    Each word must be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once in a word.
    
     
    
    Example 1:
    
    
    Input: board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
    Output: ["eat","oath"]
    Example 2:
    
    
    Input: board = [["a","b"],["c","d"]], words = ["abcb"]
    Output: []
     
    
    Constraints:
    
    m == board.length
    n == board[i].length
    1 <= m, n <= 12
    board[i][j] is a lowercase English letter.
    1 <= words.length <= 3 * 104
    1 <= words[i].length <= 10
    words[i] consists of lowercase English letters.
    All the strings of words are unique.*/

//Solution

class Solution {

    class Trie{
        Trie[] children = new Trie[26];
        boolean isEnd;
    }

    public List<String> findWords(char[][] board, String[] words) {
        Trie root = new Trie();

        for(String s : words){
            Trie curr = root;
            for(int i = 0; i < s.length(); i++){
                char ch = s.charAt(i);
                if(curr.children[ch - 97] == null) curr.children[ch - 97] = new Trie();
                curr = curr.children[ch - 97];
                if(i == s.length() - 1) curr.isEnd = true;
            }
        }

        List<String> ans = new ArrayList<>();

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                solve(i, j, board, "", root, ans);
            }
        }

        return ans;
    }

    public void solve(int i, int j,char[][] board,String s, Trie curr, List<String> ans){
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] == '.') return;
        if(curr.children[board[i][j] - 97] == null) return;
        s += board[i][j];
        if(curr.children[board[i][j] - 97].isEnd == true) {
            curr.children[board[i][j] - 97].isEnd = false; 
            ans.add(s);
        }

        char ch = board[i][j];
        board[i][j] = '.';
        solve(i - 1, j, board, s, curr.children[ch - 97], ans);
        solve(i, j + 1, board, s, curr.children[ch - 97], ans);
        solve(i + 1, j, board, s, curr.children[ch - 97], ans);
        solve(i, j - 1, board, s, curr.children[ch - 97], ans);
        board[i][j] = ch;
    }
}

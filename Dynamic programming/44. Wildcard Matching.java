//Problem
    
    /*Given an input string (s) and a pattern (p), implement wildcard pattern matching with support for '?' and '*' where:
    
    '?' Matches any single character.
    '*' Matches any sequence of characters (including the empty sequence).
    The matching should cover the entire input string (not partial).
    
     
    
    Example 1:
    
    Input: s = "aa", p = "a"
    Output: false
    Explanation: "a" does not match the entire string "aa".
    Example 2:
    
    Input: s = "aa", p = "*"
    Output: true
    Explanation: '*' matches any sequence.
    Example 3:
    
    Input: s = "cb", p = "?a"
    Output: false
    Explanation: '?' matches 'c', but the second letter is 'a', which does not match 'b'.
     
    
    Constraints:
    
    0 <= s.length, p.length <= 2000
    s contains only lowercase English letters.
    p contains only lowercase English letters, '?' or '*'.*/

//Solution

class Solution {

    int[][] dp;
    public boolean isMatch(String s, String p) {
        String rgx = "";

        for(int i = 0; i < p.length(); i++){
            if(p.charAt(i) == '*' && (rgx.length() == 0 || (rgx.length() > 0 && rgx.charAt(rgx.length() - 1) != '*'))){
                rgx += p.charAt(i);
            } else if(p.charAt(i) != '*'){
                rgx += p.charAt(i);
            }
        }

        dp = new int[s.length()][rgx.length()];

        for(int i = 0; i < s.length(); i++){
            Arrays.fill(dp[i], -1);
        }

        return solve(s.length() - 1, rgx.length() - 1, s, rgx) == 1;
    }

    public int solve(int i, int j, String s, String p){

        if(i == -1 && j == -1)return 1;
        else if (j == -1) return 0;
        else if (i == -1) return (j == 0 && p.charAt(0) == '*') ? 1 : 0;

        if(dp[i][j] == -1){
            if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
                dp[i][j] =  solve(i - 1, j - 1, s, p);
            } else if (p.charAt(j) == '*'){
                if(solve(i, j - 1, s, p) == 1 || solve(i - 1, j, s , p) == 1){
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 0;
                }   
            } else {
                dp[i][j] = 0;
            }
        }

        return dp[i][j];
    }
}

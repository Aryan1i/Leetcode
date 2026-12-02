//Problem
    
    /*Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
    
     
    
    Example 1:
    
    Input: n = 3
    Output: ["((()))","(()())","(())()","()(())","()()()"]
    Example 2:
    
    Input: n = 1
    Output: ["()"]
     
    
    Constraints:
    
    1 <= n <= 8
     
    */

//Solution

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(0,0,"", n,ans);
        return ans;
    }   

    public void solve(int o, int c, String s,int n, List<String> ans){
        if(o > n) return;
        if(o == n && c == n){
            ans.add(s);
        }

        solve(o + 1, c, s + '(', n, ans);
        if(c < o) solve(o , c + 1, s + ')',n, ans);
    }
}

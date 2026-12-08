//Problem
    
    /*Given a string s that contains parentheses and letters, remove the minimum number of invalid parentheses to make the input string valid.
    
    Return a list of unique strings that are valid with the minimum number of removals. You may return the answer in any order.
    
     
    
    Example 1:
    
    Input: s = "()())()"
    Output: ["(())()","()()()"]
    Example 2:
    
    Input: s = "(a)())()"
    Output: ["(a())()","(a)()()"]
    Example 3:
    
    Input: s = ")("
    Output: [""]
     
    
    Constraints:
    
    1 <= s.length <= 25
    s consists of lowercase English letters and parentheses '(' and ')'.
    There will be at most 20 parentheses in s.*/

//Solution


class Solution {
    HashSet<String> set = new HashSet<>();
    int maxL = 0;
    public List<String> removeInvalidParentheses(String s) {
        solve(0, 0, "", s);
        List<String> ans = new ArrayList<>();

        for(String ele : set){
            ans.add(ele);
        }

        return ans;
    }

    public void solve(int i, int c,String curr, String s){
        if(c < 0) return;
        if(i == s.length()){
            if(c == 0){
                if(curr.length() > maxL){
                    maxL = curr.length();
                    set.clear();
                }
                if(maxL == curr.length()){
                    set.add(curr);
                }
            }
            return;
        }

        if(s.charAt(i) == '(' || s.charAt(i) == ')'){
            if(s.charAt(i) == '('){
                solve(i + 1, c + 1, curr + '(' , s);
            } else {
                solve(i + 1, c - 1, curr + ')' , s);
            }

            solve(i + 1, c, curr, s);
        } else {
            solve(i + 1, c, curr += s.charAt(i) , s);
        }  
    }
}

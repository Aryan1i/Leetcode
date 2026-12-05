//Problem
    
    /*Given a string s, you can transform every letter individually to be lowercase or uppercase to create another string.
    
    Return a list of all possible strings we could create. Return the output in any order.
    
     
    
    Example 1:
    
    Input: s = "a1b2"
    Output: ["a1b2","a1B2","A1b2","A1B2"]
    Example 2:
    
    Input: s = "3z4"
    Output: ["3z4","3Z4"]
     
    
    Constraints:
    
    1 <= s.length <= 12
    s consists of lowercase English letters, uppercase English letters, and digits.*/

//Solution

class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        solve(0, ans, "", s);
        return ans;
    }

    public void solve(int idx, List<String> ans, String curr, String s){
        
        if(idx == s.length()){
            ans.add(curr);
            return;
        }

        char ch = s.charAt(idx);

        solve(idx + 1, ans, curr + ch, s);

        if (Character.isLetter(ch)) {
            if (Character.isUpperCase(ch)) {
                ch = Character.toLowerCase(ch);
            } else {
                ch = Character.toUpperCase(ch);
            }

            solve(idx + 1, ans, curr + ch, s);
        }
    }
}

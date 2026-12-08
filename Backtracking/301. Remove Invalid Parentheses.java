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
    public List<String> removeInvalidParentheses(String s) {
        Set<String> ans = new HashSet<>();

        int left = 0;
        int right = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                left++;
            } else if (ch == ')') {
                if (left > 0) {
                    left--;
                } else {
                    right++;
                }
            }
        }

        backtrack(s, 0, left, right, 0, new StringBuilder(), ans);

        return new ArrayList<>(ans);
    }

    private void backtrack(String s, int idx, int left, int right,
                           int balance, StringBuilder curr, Set<String> ans) {

        if (idx == s.length()) {
            if (left == 0 && right == 0 && balance == 0) {
                ans.add(curr.toString());
            }
            return;
        }

        char ch = s.charAt(idx);

        if (ch == '(') {
            if (left > 0) {
                backtrack(s, idx + 1, left - 1, right, balance, curr, ans);
            }

            curr.append(ch);
            backtrack(s, idx + 1, left, right, balance + 1, curr, ans);
            curr.deleteCharAt(curr.length() - 1);

        } else if (ch == ')') {
            if (right > 0) {
                backtrack(s, idx + 1, left, right - 1, balance, curr, ans);
            }

            if (balance > 0) {
                curr.append(ch);
                backtrack(s, idx + 1, left, right, balance - 1, curr, ans);
                curr.deleteCharAt(curr.length() - 1);
            }

        } else {
            curr.append(ch);
            backtrack(s, idx + 1, left, right, balance, curr, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}

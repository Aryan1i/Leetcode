    //Problem
    
    /*A valid IP address consists of exactly four integers separated by single dots. Each integer is between 0 and 255 (inclusive) and cannot have leading zeros.
    
    For example, "0.1.2.201" and "192.168.1.1" are valid IP addresses, but "0.011.255.245", "192.168.1.312" and "192.168@1.1" are invalid IP addresses.
    Given a string s containing only digits, return all possible valid IP addresses that can be formed by inserting dots into s. You are not allowed to reorder or remove any digits in s. You may return the valid IP addresses in any order.
    
     
    
    Example 1:
    
    Input: s = "25525511135"
    Output: ["255.255.11.135","255.255.111.35"]
    Example 2:
    
    Input: s = "0000"
    Output: ["0.0.0.0"]
    Example 3:
    
    Input: s = "101023"
    Output: ["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
     
    
    Constraints:
    
    1 <= s.length <= 20
    s consists of digits only.*/

//Solution


class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> restoreIpAddresses(String s) {
        solve(0, 0, s, new StringBuilder());
        return ans;
    }

    public void solve(int idx, int parts, String s, StringBuilder curr) {

        if (parts == 4) {
            if (idx == s.length()) {
                ans.add(curr.toString());
            }
            return;
        }

        for (int len = 1; len <= 3; len++) {

            if (idx + len > s.length()) {
                break;
            }

            String segment = s.substring(idx, idx + len);

            if (segment.length() > 1 && segment.charAt(0) == '0') {
                break;
            }

            int value = Integer.parseInt(segment);

            if (value > 255) {
                break;
            }

            int oldLength = curr.length();

            if (parts > 0) {
                curr.append(".");
            }

            curr.append(segment);

            solve(idx + len, parts + 1, s, curr);

            curr.setLength(oldLength);
        }
    }
}

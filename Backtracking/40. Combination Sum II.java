//Problem
    
    /*Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.
    
    Each number in candidates may only be used once in the combination.
    
    Note: The solution set must not contain duplicate combinations.
    
     
    
    Example 1:
    
    Input: candidates = [10,1,2,7,6,1,5], target = 8
    Output: 
    [
    [1,1,6],
    [1,2,5],
    [1,7],
    [2,6]
    ]
    Example 2:
    
    Input: candidates = [2,5,2,1,2], target = 5
    Output: 
    [
    [1,2,2],
    [5]
    ]
     
    
    Constraints:
    
    1 <= candidates.length <= 100
    1 <= candidates[i] <= 50
    1 <= target <= 30*/

//Solution

class Solution {
    HashMap<Integer, Integer > map = new HashMap<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n = candidates.length;
        for(int i = 0; i < n; i++){
            map.put(candidates[i], map.getOrDefault(candidates[i], 0) + 1);
        }

        int[] arr = new int[map.size()];
        int i = 0;
        for(int ele : map.keySet()){
            arr[i++] = ele;
        }

        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, 0, new ArrayList<>(), ans, arr, target);

        return ans;
    }

    public void solve(int idx, int sum, List<Integer> curr,List<List<Integer>> ans , int[] can, int t){     
        if(sum == t){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(sum > t) return;
        if(idx == can.length) return;

        int val = map.get(can[idx]);
        for(int i = 0; i <= val; i++){
            int s = 0;
            for(int j = 1; j <= i; j++){
                s += can[idx];
                curr.add(can[idx]); 
            }
            solve(idx + 1, sum + s, curr, ans, can, t);
            for(int j = 1; j <= i; j++){
                curr.remove(curr.size() - 1);
            }
        }
    }
}

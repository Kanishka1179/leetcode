
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    void backtrack(int[] arr, int target, int i,
                   List<Integer> temp, List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (i == arr.length || target < 0)
            return;

        temp.add(arr[i]);
        backtrack(arr, target - arr[i], i, temp, ans);

        temp.remove(temp.size() - 1);
        backtrack(arr, target, i + 1, temp, ans);
    }
}

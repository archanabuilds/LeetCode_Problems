class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> current = new ArrayList<>();
        solve(nums, 0, current);
        return ans;
    }

    void solve(int[] nums, int index, List<Integer> current) {

        if (index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Include
        current.add(nums[index]);
        solve(nums, index + 1, current);

        // Backtrack
        current.remove(current.size() - 1);

        // Exclude
        solve(nums, index + 1, current);
    }
}

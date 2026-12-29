class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        back(nums, ans, list, 0);
        return ans;
    }
    public void back(int[] nums, List<List<Integer>> ans, List<Integer> list, int i) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        back(nums, ans, list, i + 1);
        list.remove(list.size() - 1);
        back(nums, ans, list, i + 1);
    }
}

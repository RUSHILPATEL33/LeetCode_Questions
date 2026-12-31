class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        back(0,nums,ans);
        return ans;
    }
    public void back(int index, int[] nums, List<List<Integer>> ans){
        if (index == nums.length) {
            List<Integer> list = new ArrayList<>();
            for (int num : nums) {
                list.add(num);
            }
            ans.add(list);
            return;
        }

        for(int i =index;i<nums.length;i++){
            swap(nums,index,i);
            back(index+1,nums,ans);
            swap(nums,index,i);
        }
    }
    public void swap(int[] nums,int i, int j){
        int temp = nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}
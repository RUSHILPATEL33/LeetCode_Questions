class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;
        int i = 0;
        int sum = 0;
        for(int j =0;j<n;j++){
            sum+=nums[j];
            while(sum>=target){
                ans = Math.min(ans,j-i+1);
                sum -=nums[i];
                i++;
            }
        }
        if(ans == Integer.MAX_VALUE){
            return 0;
        }
        return ans;
    }
}
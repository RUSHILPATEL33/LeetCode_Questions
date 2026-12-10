class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n-k+1];  
        int[] freq = new int[51];

        for(int i =0;i<n;i++){
            if(nums[i]<0){
                freq[nums[i]+50]++;
            }
            if(i>=k && nums[i-k]<0){
                freq[nums[i-k]+50]--;
            }
            if(i>=k-1){
                int count =0;
                for(int j =0;j<50;j++){
                    count+=freq[j];
                    if(count>=x){
                        ans[i-k+1]=j-50;
                        break;
                    }
                }
            }
        }
        return ans;
    }
}
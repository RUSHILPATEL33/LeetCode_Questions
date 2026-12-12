class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int low =1;
        int high = 0;
        for(int num:nums){
            high = Math.max(high,num);
        }
        int ans =high;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(size(nums,mid,maxOperations)){
                ans = mid;
                high = mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public boolean size(int[] nums,int mid,int maxOperations){
        int oper=0;
        for(int num:nums){
            oper +=(num-1)/mid;
            if(oper>maxOperations){
                return false;
            } 
        }
        return true;
    }
}
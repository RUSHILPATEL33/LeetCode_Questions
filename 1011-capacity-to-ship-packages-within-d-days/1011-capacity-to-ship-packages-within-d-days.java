class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low =0;
        int high = 0;
        for(int w:weights){
            low = Math.max(low,w);
            high +=w;
        }
        while(low<=high){
            int mid = low+(high-low)/2;
            if(ship(weights,mid,days)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
    public boolean ship(int[] weights,int mid, int days){
        int day =1;
        int currwt=0;
        for(int i=0;i<weights.length;i++){
            if(currwt+weights[i]>mid){
                day++;
                currwt=0;
            }
            currwt+=weights[i];
        }
        return day<=days;
    }
}
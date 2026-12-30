class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>>ans = new ArrayList<>();
        back(1,n,k,new ArrayList<>(),ans);
        return ans;
    }
    public void back(int start,int target,int k, List<Integer> list, List<List<Integer>> ans){
        if(target==0 && k==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i =start;i<10;i++){
            if(i>target || k<=0){
                break;
            }
            list.add(i);
            back(i+1,target-i,k-1,list,ans);
            list.remove(list.size()-1);
        }
    }
}
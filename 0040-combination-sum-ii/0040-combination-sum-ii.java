class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
         back(0, target, candidates, new ArrayList<>(), ans);
        return ans;
    }
    public void back(int start, int target, int[] candidates, List<Integer> list, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i =start;i<candidates.length;i++){
            if(i > start && candidates[i]==candidates[i-1]){
                continue;
            }

            if(candidates[i]>target){
                break;
            }
            list.add(candidates[i]);
            back(i + 1, target - candidates[i], candidates, list, ans);
            list.remove(list.size() - 1);
        }
    }
}
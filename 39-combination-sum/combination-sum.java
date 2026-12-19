class Solution {
    public void findSum(int ind, int[] candidate, int target, List<Integer> ds, List<List<Integer>> ans){
        if(ind==candidate.length){
            if(target==0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if(candidate[ind]<=target){
            ds.add(candidate[ind]);
            findSum(ind,candidate,target-candidate[ind],ds,ans);
            ds.remove(ds.size()-1);
        }
        findSum(ind+1,candidate,target,ds,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidate, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds= new ArrayList<>();
        findSum(0,candidate,target,ds,ans);
        return ans;
    }
}
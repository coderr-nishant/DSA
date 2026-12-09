class Solution {
    public static void combinationsum(int[] arr, int target, int idx, List<List<Integer>> ans, List<Integer> list){
        
        if(idx==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(arr[idx]>target) {
            combinationsum(arr,target,idx+1,ans,list);
            return;
        };
        // pick
        list.add(arr[idx]);
        combinationsum(arr,target-arr[idx],idx,ans,list);

        //not pick
        list.remove(list.size()-1);
        combinationsum(arr,target,idx+1,ans,list);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        combinationsum(candidates,target,0,ans,list);
        return ans;
    }
}
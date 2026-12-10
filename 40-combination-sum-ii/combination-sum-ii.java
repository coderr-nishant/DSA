class Solution {
    public static void combinationsum(int[] arr, int target, int idx, List<List<Integer>> ans, List<Integer> list){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=idx;i<arr.length;i++){
            
            if(i>idx&&arr[i-1]==arr[i]){
                continue;
            }
            if(arr[i]>target){
                break;
            }
            //pick
            list.add(arr[i]);
            combinationsum(arr,target-arr[i],i+1,ans,list);//increase the i;
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        combinationsum(candidates,target,0,ans,list);
        return ans;
    }
}
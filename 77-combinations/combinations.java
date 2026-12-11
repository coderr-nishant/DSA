class Solution {
    public static void combination(int arr[],int idx,int k, List<List<Integer>> set, List<Integer> list){
        if(list.size()==k){
            set.add(new ArrayList<>(list));
            return;
        }
        if(list.size()>k){
            return;
        }
        if(idx<arr.length){
            //pick
            list.add(arr[idx]);
            combination(arr,idx+1,k,set,list);
            // not pick
            list.remove(list.size()-1);
            combination(arr,idx+1,k,set,list);
        }    else{
            return;
        }
        
    }
    public List<List<Integer>> combine(int n, int k) {
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=i+1;
        }
        // HashSet<List<Integer>> set=new HashSet<>();
        List<Integer> list=new ArrayList<>();
        List<List<Integer>> set=new ArrayList<>();
        combination(arr,0,k,set,list);
        // List<List<Integer>> ans=new ArrayList<>(set);
        
        return set;
    }
}
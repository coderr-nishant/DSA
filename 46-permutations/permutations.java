class Solution {
    //Method-1
    // public static void permutation(int[] arr,boolean[] mark,List<Integer> list,List<List<Integer>> ans){
    //     // TC:O(n!)
    //     //SC:O(n) ans k liye  +O(n) for mark[]

    //     if(list.size()==arr.length){
    //         ans.add(new ArrayList<>(list));
    //         return;
    //     }
    //     for(int i=0;i<arr.length;i++){
    //         if(mark[i]!=true){
    //             list.add(arr[i]);
    //             mark[i]=true;
    //             permutation(arr,mark,list,ans);
    //             list.remove(list.size()-1);
    //             mark[i]=false;
    //         }
             
    //     }
    // }
    public static void permutation(int[] nums,int idx, List<List<Integer>> ans){
        if(idx==nums.length){
            List<Integer> list=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                list.add(nums[i]);
            }
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i=idx;i<nums.length;i++){
            swap(idx,i,nums);
            permutation(nums,idx+1,ans);
            swap(idx,i,nums);
        }
    }

//Swapping Logic
    public static void swap(int i,int j,int nums[]){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    public List<List<Integer>> permute(int[] nums) {
        // List<Integer> list=new ArrayList<>(); In method:1
        List<List<Integer>> ans=new ArrayList<>(); //in method:1 and 2
        // boolean mark[]=new boolean[nums.length]; In method:1
        // permutation(nums,mark,list,ans); in method:1

        permutation(nums,0,ans);
        return ans;    
    }
}
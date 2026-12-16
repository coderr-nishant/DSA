class Solution {
    public int countQuadruplets(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        int count=0;
        for(int i=0;i<nums.length-3;i++){
            for(int j=i+1;j<nums.length-2;j++){
                for(int l=j+1;l<nums.length-1;l++){
                    int k=l+1;
                while(k<nums.length){
                    if(nums[i]+nums[j]+nums[l]==nums[k])
                    count++;
                    k++;
                }
                }
            }
        }
        return count;
    }
}
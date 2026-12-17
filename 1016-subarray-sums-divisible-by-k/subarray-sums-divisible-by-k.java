class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0,sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(map.containsKey(((sum%k)+k)%k)){
                count=count+map.get(((sum%k)+k)%k);
            }
            map.put(((sum%k)+k)%k,map.getOrDefault(((sum%k)+k)%k,0)+1);
        }
        return count;
    }
}
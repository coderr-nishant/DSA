class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length==1){
            return 0;
        }
        long sum=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        long avg=Integer.MAX_VALUE;
        int index=nums.length-1;
        long firstSum=0;
        for(int i=0;i<nums.length;i++){
            firstSum=firstSum+nums[i];
            sum=sum-nums[i];
            long avg1;
            if(nums.length-1==i){
                avg1= firstSum/(i+1);
            }else{
                 avg1=Math.abs((sum/(nums.length-1-i))-(firstSum/(i+1)));
            }
            if(avg1<avg){
                avg=avg1;
                index=i;
            }
        }
        return index;
    }
}
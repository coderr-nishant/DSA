class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int countpos=0,countneg=0;
        int i=0,j=nums.length-1;
        while(i<j&&!(countpos==1&&countneg==1)&&countpos!=2&&countneg!=2){
            if(Math.abs(nums[i])>=Math.abs(nums[j])){
                if(nums[i]<=-1){
                    countneg++;
                    i++;
                }else{
                    countpos++;
                    j--;
                }
            }else{
                countpos++;
                j--;
            }
        }
        long ans=0;
        if(countpos==2){
            return(long) nums[nums.length-1]*nums[nums.length-2]*(int)Math.pow(10,5);
        }else if(countneg==2){
            return(long) nums[0]*nums[1]*(int)Math.pow(10,5);
        }
        return(long) nums[0]*nums[nums.length-1]*(int)Math.pow(-10,5);
    }
}
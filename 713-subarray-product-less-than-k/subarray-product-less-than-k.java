class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count=0;
        
        int i=0,product=1;
        for(int j=0;j<nums.length;j++){
            product*=nums[j];
            while(i<j&&product>=k){
                product/=nums[i];
                i++;
            }
            if(product<k){
                count+=(j-i+1);
            }
        }
        return count;
    }
}
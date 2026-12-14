class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // Method:1 and TC:O(n) and SC:O(n)
        
        // HashMap<Integer,Integer> map=new HashMap<>();
        // List<Integer> list=new ArrayList<>();
        // for(int i: nums){
        //     if(!map.containsKey(i)){
        //         map.put(i,1);
        //     }else{
        //         map.put(i,map.get(i)+1);
        //     }
        // }
        // for(Map.Entry<Integer,Integer> entry: map.entrySet()){
        //     if(entry.getValue()>(nums.length/3)){
        //         list.add(entry.getKey());
        //     }
        // }
        // return list;


        //Method:2 and it's TC:O(n) and SC:O(1);

        int el1=Integer.MIN_VALUE,el2=Integer.MIN_VALUE;
        int count1=0,count2=0;
        for(int i=0;i<nums.length;i++){
            if(count1==0&&nums[i]!=el2){
                el1=nums[i];
                count1++;
            }else if(count2==0&&nums[i]!=el1){
                el2=nums[i];
                count2++;
            }else if(nums[i]==el1){
                count1++;
            }else if(nums[i]==el2){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }
        int mini=nums.length/3 +1;
        int cnt1=0,cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(el1==nums[i]) cnt1++;
            else if(el2==nums[i]) cnt2++;
        }
        List<Integer> list=new ArrayList<>();
        if(cnt1>=mini){
            list.add(el1);
        }
        if(cnt2>=mini){
            list.add(el2);
        }
        return list;
    }
}
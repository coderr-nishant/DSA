class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        if(bulbs.size()==0||bulbs.size()==1){
            return bulbs;
        }
        int arr[]=new int[101];
        Arrays.fill(arr,0);
        for(int i:bulbs){
            if(arr[i]==0){
                arr[i]=1;
            }else{
                arr[i]=0;
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                list.add(i);
            }
        }
        return list;
    }
}
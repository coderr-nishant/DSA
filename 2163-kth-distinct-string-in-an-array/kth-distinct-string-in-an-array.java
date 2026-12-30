class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list=new ArrayList<>();
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(map.get(s)==1){
                list.add(s);
                k--;
                if(k==0) break;
            }
        }
        if(k!=0) return "";
        return list.get(list.size()-1);
    }
}
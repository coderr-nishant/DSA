class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int distinct=0;
        for(int i=0;i<26;i++){
            if(arr[i]>0){
                distinct++;
            }
        }
        int remove=distinct-k,count=0;
        for(int i=0;i<26&&remove>0;i++){
            if(arr[i]>0){
                count+=arr[i];
                remove--;
            }
        }
        return count;
    }
}
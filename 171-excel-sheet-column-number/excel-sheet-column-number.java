class Solution {
    public int titleToNumber(String columnTitle) {
        int arr[]=new int[26];
        for(int i=0;i<26;i++){
            arr[i]=i+1;
        }
        int ans=0;
        int idx=0;
        while(idx<columnTitle.length()){
            ans = ans * 26 + arr[columnTitle.charAt(idx) - 'A'];
            idx++;
        }
        return ans;
    }
}
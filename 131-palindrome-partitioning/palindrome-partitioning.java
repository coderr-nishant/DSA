class Solution {
    public static boolean isPalindrome(String str,int start,int end){
        while(start<end){
            if(str.charAt(start)!=str.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
    public static void palindrome(String s,int idx,List<String> list,List<List<String>> ans){
        if(idx==s.length()){
            ans.add(new ArrayList<>(list));
            return;
        } 
        for(int i=idx;i<s.length();i++){
            if(isPalindrome(s,idx,i)){
                list.add(s.substring(idx,i+1));
                palindrome(s,i+1,list,ans);
                list.remove(list.size()-1);
            
            }
        }
        
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String> list=new ArrayList<>();
        palindrome(s,0,list,ans);
        return ans;

    }
}
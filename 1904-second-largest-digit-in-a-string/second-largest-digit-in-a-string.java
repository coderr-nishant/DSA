class Solution {
    public int secondHighest(String s) {
        int max=-1,secondMax=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i)-'0';
                if(num>max){
                    secondMax=max;
                    max=num;
                }else if(max>num&&num>secondMax){
                    secondMax=num;
                }
            }
        }
        return secondMax;
    }
}
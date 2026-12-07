class Solution {
    public int compress(char[] chars) {
        int index=0;
        int i=0;
        while(i<chars.length){
            int count=0;
            char ch= chars[i];
            while(i<chars.length&&ch==chars[i]){
                count++;
                i++;
            }
            chars[index++]=ch;
            if(count>1){
                String num=String.valueOf(count);
                for(int j=0;j<num.length();j++){
                    chars[index++]=num.charAt(j);
                }
            }
        }
        return index;
    }
}
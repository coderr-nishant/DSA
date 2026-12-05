class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
            }else if(s.charAt(i)-'a'==stack.peek()-'a'+1||s.charAt(i)-'a'==stack.peek()-'a'-1||s.charAt(i)-'a'==stack.peek()-'a'+25||s.charAt(i)-'a'==stack.peek()-'a'-25){
                stack.pop();
            }else{
                stack.push(s.charAt(i));
            }
        }
        while(!stack.isEmpty()){
            sb.insert(0,stack.pop());
        }
        return sb.toString();
    }
}
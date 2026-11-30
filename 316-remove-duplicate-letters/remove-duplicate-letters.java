class Solution {
    public String removeDuplicateLetters(String s) {
        HashMap<Character,Integer>firstOccurrence=new HashMap<>();
        HashMap<Character,Integer>lastOccurrence=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(!firstOccurrence.containsKey(s.charAt(i))){
                firstOccurrence.put(s.charAt(i),i);
            }
        }
        for(int i=s.length()-1;i>=0;i--){
            if(!lastOccurrence.containsKey(s.charAt(i))){
                lastOccurrence.put(s.charAt(i),i);
            }
        } 
        StringBuilder sb=new StringBuilder();
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (stack.contains(ch)) {
                continue;
            }
            if(stack.isEmpty()){
                stack.push(ch);
            }else{
                while((!stack.isEmpty())&&stack.peek()>ch&&lastOccurrence.get(stack.peek())>i){
                    stack.pop();
                }
                stack.push(ch);
            }
        }
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return (sb.reverse()).toString();
    }
}
class Solution {
    public boolean isValid(String s) {
        // Stack<Character> stack=new Stack<>();
        // for(char ch:s.toCharArray()){
        //     if(ch=='(')
        //     stack.push(')');
        //     else if(ch=='{')
        //     stack.push('}');
        //     else if(ch=='[')
        //     stack.push(']');
        //     else if(stack.isEmpty()||stack.pop()!=ch)
        //     return false;
        // }
        // return stack.isEmpty();

        HashMap<Character,Character> map=new HashMap<>();
        Deque<Character> stack=new ArrayDeque<>();
        map.put(')','(');
        map.put('}','{');
        map.put(']','[');
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                if(!stack.isEmpty()){
                    if(stack.peek()!=map.get(ch))
                    return false;
                    else
                    stack.pop();
                }
                else{
                    return false;
                }
            }
            else{
                stack.push(ch);
            }
        }
        return stack.isEmpty();
    }
}
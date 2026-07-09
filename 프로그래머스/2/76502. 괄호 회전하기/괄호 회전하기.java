import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        
        Stack<Integer> stack;
        
        boolean tf = true;
        
        for(int i = 0;i<s.length();i++) {
            stack = new Stack<>();
            tf = true;
            for(int j = i;j<i+s.length();j++) {
                if(s.charAt(j%s.length()) == '(') stack.push(1);
                else if(s.charAt(j%s.length()) == '[') stack.push(2);
                else if(s.charAt(j%s.length()) == '{') stack.push(3);
                else if(s.charAt(j%s.length()) == ')' && !stack.isEmpty() && stack.peek() == 1) stack.pop();
                else if(s.charAt(j%s.length()) == ']' && !stack.isEmpty() && stack.peek() == 2) stack.pop();
                else if(s.charAt(j%s.length()) == '}' && !stack.isEmpty() && stack.peek() == 3) stack.pop();
                else tf = false;
            }
            if(tf && stack.isEmpty()) answer++;
        }
        
        return answer;
    }
}
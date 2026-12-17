import java.util.Stack;

class Solution {
    public String solution(String number, int k) {
        String answer = "";
        
        Stack<Character> stack = new Stack<>();
        int cnt = 0;
        
        for(int i = 0;i<number.length();i++) {
            //System.out.println(stack);
            
            if(cnt == k) break;
            
            while(!stack.isEmpty() && stack.peek() < number.charAt(i)) {
                if(cnt == k) break;
                stack.pop();
                cnt++;
            }
            stack.push(number.charAt(i));
            
        }
        while(cnt<k) {
            stack.pop();
            cnt++;
        }
        int goal = number.length() - cnt - stack.size();
        //System.out.println(goal);
       
        for(int i = number.length()-goal; i<number.length(); i++) {
            stack.push(number.charAt(i));
        }
        //System.out.println(stack);

            
        
        StringBuilder sb = new StringBuilder();
        for(int i =0; i<stack.size(); i++) {
            sb.append(stack.get(i));
        }
        answer = sb.toString();
        return answer;
    }
}
import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        
        Stack<Integer> cache = new Stack<>();
        Queue<Integer> con = new LinkedList<>();
        
        for(int i = 0;i<order.length;i++) {
            con.add(i+1);
        }
        
        int i = 0;
        int length = order.length;
        while(i<length) {
            
            if(!con.isEmpty() && con.peek() == order[i]) {
                answer++;
                con.poll();
                i++;
            } else if(!cache.isEmpty() && cache.peek() == order[i]) {
                answer++;
                cache.pop();
                i++;
            } else if(!con.isEmpty()) {
                cache.add(con.poll());
            } else {
                break;
            }
             
            
        }
        
        return answer;
    }
}
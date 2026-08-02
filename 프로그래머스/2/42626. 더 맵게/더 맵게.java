import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        
        PriorityQueue<Long> q = new PriorityQueue<>();

        for(int i : scoville) {
            q.add((long)i);
        }
        
        while(true) {
            if(q.size() == 1 && q.peek()<K) return -1;
            if(q.peek()>=K) break;
            
            
            long a = q.poll();
            long b = q.poll();
            
            long sum = a + b*2;
            q.add(sum);
            
            answer++;
        }
        
        return answer;
    }
}
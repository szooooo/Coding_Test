import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        int answer = -2;
        
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();
        
        for(int i : queue1) {
            q1.add(i);
        }
        for(int i : queue2) {
            q2.add(i);
        }
        int cnt = 0;
        long sum1 = 0;
        long sum2 = 0;
        
        for(int i : q1) {
            sum1+=i;
        }
        for(int i : q2) {
            sum2+=i;
        }
        if((sum1+sum2)%2!=0) return -1;
        while(true) {
            if(cnt>(q1.size()+q2.size())*2) return -1;
            
            if(q1.isEmpty()) {
                return -1;
            }
            if(q2.isEmpty()) {
                return -1;
            }
            
            if(sum1>sum2) {
                sum1-=q1.peek();
                sum2+=q1.peek();
                q2.add(q1.poll());
            } else if(sum1<sum2) {
                sum1+=q2.peek();
                sum2-=q2.peek();
                q1.add(q2.poll());
            } else if(sum1==sum2) {
                break;
            }
            
            cnt++;
            
            
        }
        answer = cnt;
        
        return answer;
    }
    
}
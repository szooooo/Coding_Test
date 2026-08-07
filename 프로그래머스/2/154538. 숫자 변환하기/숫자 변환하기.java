import java.util.*;

class Solution {
    public int solution(int x, int y, int n) {
        int answer = 0;
        Integer[] dp = new Integer[y+1];
        boolean[] visited = new boolean[y+1];
        
        
        PriorityQueue<Integer> q = new PriorityQueue<>();
        q.add(x);
        dp[x] = 0;
        int cnt = 1;
        while(!q.isEmpty()) {
            
            int num = q.poll();
            
            if(visited[num] == true) continue;
            visited[num] = true;
                
            if(num+n<=y){
                 q.add(num+n);
                if(dp[num+n]==null||dp[num+n]>dp[num]+1) dp[num+n] = dp[num]+1;
            }
            if(num*2<=y) {
                q.add(num*2);
                if(dp[num*2]==null||dp[num*2]>dp[num]+1) dp[num*2] = dp[num]+1;
            }
            if(num*3<=y) {
                 q.add(num*3);
                 if(dp[num*3]==null||dp[num*3]>dp[num]+1) dp[num*3] = dp[num]+1;
            } 
            
            
        }
        
        if(dp[y]!=null) answer=dp[y];
        else answer = -1;
        return answer;
    }
}
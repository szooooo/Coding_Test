import java.util.*;

class Solution {
    public int solution(int n, int k) {
        int answer = 0;
                
        String num = Integer.toString(n, k);
        
        Deque<String> q = new LinkedList<>();
        
        for(int i = 0;i<num.length();i++) {
            q.add(String.valueOf(num.charAt(i)));
        }
        String temp = "";
        
        Queue<String> opp = new LinkedList<>();
                
        while(!q.isEmpty()) {
            
            String cur = q.poll();
            if(cur.equals("0")) {
                opp.add(temp);
                temp = "";
            } else {
                temp += cur;
            }
            if(q.isEmpty()) opp.add(temp);
        }
        
        for(String arr : opp) {
            if(arr.isEmpty()) continue;
            Long a = Long.parseLong(arr);
            if(isPrime(a)) answer++;
        }
        
    
        
        return answer;
    }
    
    public boolean isPrime(Long n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
import java.util.*;

class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        
        String num = Integer.toString(n,k);
        System.out.println(num);
        
        Queue<String> q = new LinkedList<>();
        for(int i = 0;i<num.length();i++) {
            char c = num.charAt(i);
            q.add(Character.toString(c));
        }
        
        ArrayList<String> list = new ArrayList<>();
        
        String temp = "";
        while(!q.isEmpty()) {
            String str = q.poll();
            if(str.equals("0")) {
                if(temp.equals("")) continue;
                list.add(temp);
                temp ="";
            } else {
                temp+=str;
            }
        }
        if(!temp.equals("")) list.add(temp);
        
        for(int i = 0;i<list.size();i++) {
            Long a = Long.parseLong(list.get(i));
            if(isPrime(a)) answer++;
        }
        
        
        return answer;
    }
    
    public static boolean isPrime(Long n ) {
        if(n<2) return false;
        //2,3은 소수
        if(n==2||n==3) return true;
        //2,3으로 나눠지면 소수아님
        if(n%2 == 0 || n%3==0) return false;
        //소수의 후보는 2,3으로 나눠지지 않는 6i-1, 6i+1뿐이다
        for(long i = 5; i * i <= n ; i=i+6) {
            if(n%i == 0 || n % (i+2) == 0) return false;
        }
        
        return true;
    }
}
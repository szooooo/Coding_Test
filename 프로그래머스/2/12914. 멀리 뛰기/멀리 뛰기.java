class Solution {
    public long solution(int n) {
        long answer = 0;
        int[] dp = new int[n];
        if(n==1) return 1;
        dp[0] = 1;
        dp[1] = 2;
        if(n<2) return dp[n];
        for(int i =2 ;i<n;i++) {
            dp[i] = dp[i-1]%1234567+dp[i-2]%1234567;
        }
        answer = dp[n-1]%1234567;
        
        return answer;
    }
}

/*
1칸
1번

2칸

1+1
2
2번

3칸
1 1 1
1 2
2 1
3번

4칸
1 1 1 1
1 1 2
1 2 1
2 1 1 
2 2
5번

f(n) = f(n-1)+f(n-2)

*/
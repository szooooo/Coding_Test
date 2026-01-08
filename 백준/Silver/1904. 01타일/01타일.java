import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        long[] dp = new long[N+1];

        dp[0] = 1;
        dp[1] = 2;

        for(int i = 2; i<N; i++) {
            dp[i] = (dp[i-1]+dp[i-2])%15746;
            dp[i] = dp[i]%15746;
        }
        System.out.println(dp[N-1]);

    }

}
import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {

    static int[][]  dp = new int[30][30];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int[] nd = new int[N];
        int[] money = new int[N];
        for(int i = 0; i<N;i++) {
            st = new StringTokenizer(br.readLine());
            nd[i] = Integer.parseInt(st.nextToken());
            money[i] = Integer.parseInt(st.nextToken());
        }
        int[] dp = new int[N+1];
        Arrays.fill(dp,0);

        int today = 0;
        for(int  i = 0; i<N; i++) {
            if(i+nd[i]<=N)
                dp[nd[i]+i] = Math.max(dp[i]+money[i], dp[nd[i]+i]);
            dp[i+1] = Math.max(dp[i+1], dp[i]);
            //System.out.println(dp[nd[i]]);
        }

        System.out.println(dp[N]);
        //System.out.println(max);
    }

}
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
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        for(int i = 0; i<N; i++) {
            st= new StringTokenizer(br.readLine(), " ");
            int b = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());

            sb.append(com(a,b)).append('\n');
        }

        System.out.println(sb);

    }

    static int com(int n, int r) {
        if(dp[n][r] > 0) {
            return dp[n][r];
        }

        if(n==r || r == 0) {
            return dp[n][r] = 1;
        }

        return dp[n][r] = com(n-1,r-1) +com(n-1,r);
    }

}

import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int[][] dp = new int[a+1][b+1];


        for(int i = 0; i<a+1; i++) {
            for(int j = 0; j<b+1;j++) {
                if(i == j) dp[i][j] = 0;
                else dp[i][j] = 0;
            }
        }

        System.out.println(binomial_coeffcient(a,b,dp));

    }

    static int binomial_coeffcient(int N, int K,int[][] arr) {

        for(int i = 0; i<N+1;i++) {
            arr[i][0] = 1;
        }

        for(int i = 1; i<N+1; i++) {
            for(int j = 1; j<K+1;j++) {
                arr[i][j] = (arr[i-1][j]%10007) + (arr[i-1][j-1]%10007);
            }
        }
        return arr[N][K]%10007;
    }

}

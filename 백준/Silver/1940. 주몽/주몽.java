import java.util.*;
import java.io.*;
import java.lang.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        //1 2 3 4 5 7
        int sp = 0;
        int ep = N-1;
        int cnt = 0;

        while(sp<ep) {
            if(arr[sp] + arr[ep] < M) {
                sp++;
            } else if(arr[sp] + arr[ep] > M) {
                ep--;
            } else if(arr[sp] + arr[ep] == M) {
                cnt++;
                sp++;
                ep--;
            }
        }

        System.out.println(cnt);


    }
}
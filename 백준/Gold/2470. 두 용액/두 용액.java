import java.util.*;
import java.io.*;
import java.lang.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        int[] arr = new int[T];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i<T;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);

        int sp = 0;
        int ep = T-1;
        int min = Integer.MAX_VALUE;
        int a1 = 0;
        int a2 = 0;

        while(sp<ep) {
            int sum = arr[sp] + arr[ep];

            if(min > Math.abs(sum)) {
                min = Math.abs(sum);
                a1 = arr[sp];
                a2 = arr[ep];
                if(sum == 0) break;
            }

            if(sum < 0) sp++;
            else ep--;
        }


        System.out.printf("%d %d", a1,a2);


    }
}
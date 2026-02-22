import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int start = 0;
        int end = N - 1;
        int min = Math.abs(arr[0]+arr[N-1]);
        int distance = Integer.MAX_VALUE;
        int sum = 0;
        int[] ans = new int[2];

        while (start < end) {
            sum = arr[start] + arr[end];
            distance = Math.abs(sum);

            if (min >= distance) {
                min = distance;
                ans[0] = arr[start];
                ans[1] = arr[end];
            }




            if (sum < 0) {
                start += 1;
            } else if(sum > 0) {
                end -= 1;
            } else {
                System.out.printf("%d %d",arr[start],arr[end]);
                return;
            }
        }
        sb.append(ans[0]).append(" ").append(ans[1]);
        System.out.println(sb);

    }


}



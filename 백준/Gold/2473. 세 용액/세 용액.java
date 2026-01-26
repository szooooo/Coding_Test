import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] water = new long[N];
        for (int i = 0; i < N; i++) {
            water[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(water);

        int startpoint = 0;
        int endpoint = N-1;
        int[] ans = new int[3];
        long min = Long.MAX_VALUE;

        for(int i = 0 ;i <N-2; i++) {
            startpoint = i+1;
            endpoint = N-1;

            while(startpoint < endpoint) {
                long sum = water[i] + water[startpoint] + water[endpoint];
                if(Math.abs(sum)<min) {
                    min = Math.abs(sum);
                    ans[0] = i;
                    ans[1] = startpoint;
                    ans[2] = endpoint;
                }

                if(sum > 0) endpoint--;
                else if(sum < 0) startpoint++;
                else {
                    System.out.println(water[i]+" "+water[startpoint]+" "+water[endpoint]);
                    return;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(water[ans[0]]).append(" ").append(water[ans[1]]).append(" ").append(water[ans[2]]);
        System.out.println(sb);
    }

}

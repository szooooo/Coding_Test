import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {
    static int N;
    static long M, max;
    static int[] arr;
    static long result = Long.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Long.parseLong(st.nextToken());
        arr = new int[N];

        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(br.readLine());
            max = Math.max(max, arr[i]);
        }
        Arrays.sort(arr);

        solve();
        System.out.println(result);
    }
    static void solve(){
        long low = 0;
        long high = M*max;

        while (low <= high) {
            long mid = (low + high)/2;
            long sum = 0;
            for (long index : arr) {
                long count = mid/index;

                if (sum >= M) {
                    break;
                }
                sum+=count;
            }
            if (sum >= M) {
                high = mid-1;
                result = Math.min(mid, result);
            } else {
                low = mid + 1;
            }
        }
    }

}



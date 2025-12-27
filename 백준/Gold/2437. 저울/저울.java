import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        // 1 1 2 3 6 7 30

        Arrays.sort(arr);

        int sum = 0;

        for(int i = 0; i<N; i++ ) {
            if(arr[i]> sum+1) break;
            sum+=arr[i];
        }

        System.out.println(sum+1);


    }
}
import java.util.*;
import java.io.*;
import java.lang.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N*N];
        for(int i = 0; i<N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int j = i*N; j<N*(i+1); j++) {
                arr[j] = Integer.parseInt(st.nextToken());
            }
        }
        Arrays.sort(arr);

        System.out.println(arr[N*N-N]);



    }
}

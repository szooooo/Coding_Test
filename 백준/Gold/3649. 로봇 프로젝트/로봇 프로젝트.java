import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String s = null;


        while((s = br.readLine()) != null) {
            int N = Integer.parseInt(s)*10000000;
            int T = Integer.parseInt(br.readLine());
            boolean flag = false;
            long[] arr = new long[T];
            for (int i = 0; i < T; i++) {
                arr[i] = Integer.parseInt(br.readLine());
            }
            int start = 0;
            int end = T - 1;
            Arrays.sort(arr);


            while (start < end) {
                long sum = arr[start] + arr[end];

                if (sum > N) {
                    end--;
                } else if (sum < N) {
                    start++;
                } else {
                    System.out.printf("yes %d %d\n", arr[start], arr[end]);
                    flag = true;
                    break;
                }

            }
            if (!flag) {
                System.out.println("danger");
            }
            s = null;
        }
    }
}



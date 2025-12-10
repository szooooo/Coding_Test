import java.util.*;
import java.io.*;
import java.text.NumberFormat;
import java.lang.Math.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];


        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int x = Integer.parseInt(br.readLine());

        Arrays.sort(arr);

        int cnt = 0;
        int sp = 0;
        int ep = n-1;
        int min = Integer.MAX_VALUE;

        //1 2 3 5 7 9 10 11 12
        while(sp<ep){
                if (arr[sp] + arr[ep] < x) sp++;
                else if (arr[sp] + arr[ep] == x) {
                    sp++;
                    ep--;
                    cnt++;
                } else if(arr[sp] + arr[ep] > x) {
                    ep--;
                }

        }

        System.out.println(cnt);
    }

}
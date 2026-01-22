import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {


    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int cnt = 0;
        int copy = N;

        while(true) {
            N = ((N%10)*10 + (((N/10)+N%10))%10);
            cnt++;

            if(copy == N) break;
        }
        System.out.println(cnt);


    }
}

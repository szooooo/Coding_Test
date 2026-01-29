import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int cnt = N;
        StringBuilder sb = new StringBuilder();

        for(int i = N-1; i>=0; i--) {
            for(int j = N-1; j>i; j--) {
                sb.append(" ");
            }

            for(int j = 0; j<i*2+1; j++) {
                sb.append("*");
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }
}

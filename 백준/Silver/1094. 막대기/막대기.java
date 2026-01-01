import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int X = Integer.parseInt(br.readLine());
        int length = 64;
        int cur = 64;
        int answer = 1;

        if(X==64)
            bw.write("1");
        else {
            while(true) {
                cur /= 2;
                length -= cur;
                if(length<X) {
                    answer++;
                    length += cur;
                } else if(length==X)
                    break;
            }
            bw.write(answer+"");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}
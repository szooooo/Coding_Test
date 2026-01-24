import java.math.BigInteger;
import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n1 = Integer.parseInt(st.nextToken());
        int average = Integer.parseInt(st.nextToken());
        System.out.println(average*2 - n1);

    }

}

import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {


    public static void main(String[] args) throws Exception {

        boolean[] check = new boolean[10001];

        for(int i =1; i<10001;i++){
            int n = d(i);

            if(n<10001) {
                check[n] = true;
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 1; i<10001; i++) {
            if(!check[i]) {
                sb.append(i).append('\n');
            }
        }
        System.out.println(sb);
    }

    static int d(int n){
        int sum = n;

        while(n != 0) {
            sum += n%10;
            n = n/10;
        }
        return sum;
    }
}

import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {

    static int[][]  dp = new int[30][30];

    public static void main(String[] args) throws IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

       String[] c1 = br.readLine().split("");
       String[] c2 = br.readLine().split("");

       int[][] CB = new int[c1.length+1][c2.length+1];
        for(int i = 0 ;i<c1.length; i++) {
            for(int j = 0 ; j<c2.length;j++) {
                CB[i][j] = 0;
            }
        }

       for(int i = 0 ;i<c1.length; i++) {
           for(int j = 0 ; j<c2.length;j++) {
               if(c1[i].equals(c2[j])) {
                   CB[i+1][j+1] = CB[i][j]+1;
               } else {
                   CB[i+1][j+1] = Math.max(CB[i+1][j] , CB[i][j+1]);
               }
           }
       }
       /*
       ACAYKP
        CAPCAK
        */

        for(int i = 0 ;i<c1.length; i++) {
            for(int j = 0 ; j<c2.length;j++) {
                //System.out.printf("%d ", CB[i][j]);
            }
            //System.out.println();
        }
       System.out.println(CB[c1.length][c2.length]);

    }

}

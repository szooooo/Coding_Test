import java.util.*;
import java.io.*;
import java.text.NumberFormat;



public class Main {


    public static void main(String[] args) throws IOException {
//        double sm = 5000000;
//        double p = 20;
//        double m = p/100;
//        System.out.printf("%d%% 수익률 기준\n", (int)p);
//        for(int i = 0 ; i<6; i++) {
//            sm *= m+1;
//            sm += 500000;
//            System.out.printf("%d년 : ", i+1);
//            System.out.println(NumberFormat.getInstance().format(sm));
//        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr =  new int[3];

        for(int i = 0; i<3; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int min;
        int temp;
        int key = 0;
        for(int i = 0; i<3; i++) {
            min = arr[i];
            //System.out.println(min);
            for(int j = i+1;j<3;j++) {
                if(min > arr[j]) {
                    min = arr[j];
                    key = j;
                }
            }
            if(arr[i] > min) {
                temp = arr[i];
                arr[i] = arr[key];
                arr[key] = temp;
            }

        }
        System.out.println(arr[1]);
//        for(int i = 0; i<3; i++) {
//            System.out.println(arr[i]);
//        }


    }

}


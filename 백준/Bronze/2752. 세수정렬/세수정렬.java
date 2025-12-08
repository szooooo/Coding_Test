import java.util.*;
import java.io.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] arr = new int[3];
        for(int i = 0; i<3; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int temp;

        for(int i = 0; i<2; i++) {
            if(arr[i] > arr[i+1]) {
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        for(int i = 0; i<2; i++) {
            if(arr[i] > arr[i+1]) {
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }

        for(int i = 0; i<3; i++) {
            System.out.printf("%d ",arr[i]);
        }



    }

}
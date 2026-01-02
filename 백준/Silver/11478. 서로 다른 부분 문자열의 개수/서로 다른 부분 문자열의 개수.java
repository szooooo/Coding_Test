import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();
        HashSet<String> h = new HashSet<>();

        int cnt = 1;

        for(int j = 0; j<str.length(); j++) {
            for(int i = 0; i<str.length()-j; i++) {
                //System.out.println(str.substring(i,i+cnt));
                h.add(str.substring(i,i+cnt));
            }
            cnt++;
        }

        int ans = h.size();
        System.out.println(ans);


    }
}
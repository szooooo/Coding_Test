import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();

        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String a =  st.nextToken();
            String b = st.nextToken();
            if(b.equals("enter")) {
                set.add(a);
            } else {
                set.remove(a);
            }
        }

        List<String> result = new ArrayList<>(set);
        result.sort(Collections.reverseOrder());

        for(String str : result) {
            bw.write(str+"\n");
        }

        bw.flush();
        bw.close();
        br.close();

    }
}



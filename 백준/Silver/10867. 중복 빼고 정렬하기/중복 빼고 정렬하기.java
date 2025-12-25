import java.util.*;
import java.io.*;
import java.lang.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        HashSet<Integer> hashSet = new HashSet<Integer>();


        for(int i = 0; i<N; i++ ) {
            hashSet.add(Integer.valueOf(st.nextToken()));
        }

        ArrayList<Integer> arrayList = new ArrayList<Integer>(hashSet);
        Collections.sort(arrayList);

        StringBuilder sb = new StringBuilder();

        for(int i : arrayList) {
            sb.append(i).append(" ");
        }
        System.out.println(sb.toString());


    }
}
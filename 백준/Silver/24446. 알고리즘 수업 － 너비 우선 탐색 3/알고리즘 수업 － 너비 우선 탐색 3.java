import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    static ArrayList<ArrayList<Integer>> arr;
    static int d[];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken())-1;

        arr = new ArrayList<>();
        d = new int[N];

        for(int i = 0; i<N;i++) {
            arr.add(new ArrayList<>());
            d[i] = -1;
        }

        for(int i=0; i<M;i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken())-1;
            int y = Integer.parseInt(st.nextToken())-1;
            arr.get(x).add(y);
            arr.get(y).add(x);
        }

        d[R] = 0;
        bfs(R);

        for(int i = 0; i<N;i++) {
            bw.write(d[i]+"\n");
        }
        bw.flush();
        br.close();
        bw.close();

    }


    static void bfs(int r) {
        Queue<Integer> q = new LinkedList<>();
        q.add(r);

        while(!q.isEmpty()) {
            int num = q.poll();
            for(int i = 0 ; i<arr.get(num).size();i++) {
                int temp = arr.get(num).get(i);
                if(d[temp]==-1) {
                    d[temp] = d[num] + 1;
                    q.add(temp);
                }
            }
        }
    }
}

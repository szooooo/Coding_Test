import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    static int N,K;
    static int[] time = new int[100001];
    static int minTime = Integer.MAX_VALUE;
    static int cnt = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N =  Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        if (N >= K) {
            System.out.println((N-K)+"\n1");
            return;
        }

        bfs();
        System.out.println(minTime+"\n"+cnt);

    }
    static void bfs() {
        Queue<Integer> q = new LinkedList<>();
        q.add(N);
        time[N] = 1;

        while(!q.isEmpty()) {
            int num = q.poll();

            if(minTime<time[num]) return;
            for(int i = 0;i<3;i++) {
                int next;

                if(i==0) next = num+1;
                else if(i==1) next = num-1;
                else next = num*2;

                if(next<0 || next>100000) continue;

                if(next == K) {
                    minTime = time[num];
                    cnt++;
                }

                if(time[next]==0 || time[next]==time[num]+1) {
                    q.add(next);
                    time[next] = time[num]+1;
                }
            }

        }
    }


}



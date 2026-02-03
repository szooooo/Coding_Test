import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] dir = new int[2];

        int F = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int G = Integer.parseInt(st.nextToken());
        dir[0] = Integer.parseInt(st.nextToken());
        dir[1] = -Integer.parseInt(st.nextToken());

        Queue<Integer> q = new LinkedList<>();
        q.add(S);
        int[] cnt = new int[F+1];

        boolean[] check = new boolean[F+1];
        check[S] = true;
        cnt[S] = 0;


        while(!q.isEmpty()) {
            int num = q.poll();

            if(num == G) {
                System.out.println(cnt[G]);
                return;
            }

            for(int i = 0; i<2; i++) {
                int next = num + dir[i];
                if(next>F || next <1) continue;

                if(!check[next]) {
                    check[next] = true;
                    q.add(next);
                    cnt[next] = cnt[num] + 1;
                }
            }
        }
        System.out.println("use the stairs");

    }
}

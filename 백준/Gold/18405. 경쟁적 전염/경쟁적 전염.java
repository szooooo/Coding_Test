import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;

class Virus implements Comparable<Virus> {
    int r, c, num, time;

    public Virus(int r, int c, int num, int time) {
        this.r = r;
        this.c = c;
        this.num = num;
        this.time = time;
    }

    @Override
    public int compareTo(Virus o) {
        return this.num - o.num;
    }
}

public class Main {

    static int N, K, S, X, Y;
    static int[][] arr;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        arr = new int[N][N];
        List<Virus> list = new ArrayList<>();

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
                if(arr[i][j] != 0) {
                    list.add(new Virus(i, j, arr[i][j], 0));
                }
            }
        }

        Collections.sort(list);
        Queue<Virus> q = new LinkedList<>();

        for (Virus v : list) {
            q.offer(v);
        }

        st = new StringTokenizer(br.readLine());
        S = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());
        Y = Integer.parseInt(st.nextToken());

        while (!q.isEmpty()) {
            Virus cur = q.poll();

            if(cur.time == S) break;

            for(int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];

                if(nr>=0 && nr<N && nc>=0 && nc<N) {
                    if (arr[nr][nc] == 0) {
                        arr[nr][nc] = cur.num;
                        q.offer(new Virus(nr, nc, cur.num, cur.time+1));
                    }
                }
            }
        }
        System.out.println(arr[X - 1][Y - 1]);


    }
}



import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {
    static int N, M;
    static int[][] map;
    static boolean[][] visited;
    static int cheeseCnt;
    static int[] rangeX = {-1, 1, 0, 0};
    static int[] rangeY = {0,0,-1,1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        for(int i = 0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j<M;j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        visited = new boolean[N][M];

        int ans;
        for(ans = 0; isCheese(); ans++) {
            for(boolean[] arr : visited) {
                Arrays.fill(arr, false);
            }
            visited[0][0] = true;
            cheeseCnt = 0;

            dfs(0, 0);
        }

        bw.write(ans+"\n"+cheeseCnt+"\n");
        bw.flush();
        bw.close();
        br.close();

    }

    static boolean isCheese() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 2) {
                    map[i][j] = 0;
                }
            }
        }

        for(int i = 0; i<N;i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    static void dfs(int x, int y) {
        for(int i = 0; i<4; i++) {
            int dx = x+rangeX[i];
            int dy = y+rangeY[i];

            if(dx<0||dx>=N||dy<0||dy>=M) {
                continue;
            }

            if (!visited[dx][dy]) {
                visited[dx][dy] = true;
                if(map[dx][dy] == 1) {
                    map[dx][dy] = 2;
                    cheeseCnt++;
                } else {
                    dfs(dx,dy);
                }
            }
        }
    }
}



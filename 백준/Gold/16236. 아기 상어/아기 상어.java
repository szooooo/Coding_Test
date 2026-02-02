import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;



public class Main {

    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        map = new int[N][N];
        int[] cur = null;
        StringTokenizer st;

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 9) {
                    cur = new int[]{i,j};
                    map[i][j] = 0;
                }
            }
        }

        int size = 2;
        int eat = 0;
        int move = 0;

        while(true) {
            PriorityQueue<int[]> q = new PriorityQueue<>((o1,o2)->
                    o1[2] != o2[2] ? Integer.compare(o1[2], o2[2]) :
                            (o1[0] != o2[0] ? Integer.compare(o1[0],o2[0]) :
                                    Integer.compare(o1[1], o2[1])));
            boolean[][] visit = new boolean[N][N];

            q.add(new int[]{cur[0],cur[1],0});
            visit[cur[0]][cur[1]] = true;

            boolean ck = false;

            while(!q.isEmpty()) {
                cur = q.poll();

                if(map[cur[0]][cur[1]] != 0 && map[cur[0]][cur[1]]<size) {
                    map[cur[0]][cur[1]] = 0;
                    eat++;
                    move += cur[2];
                    ck = true;
                    break;
                }

                for(int k = 0;k<4; k++) {
                    int ny = cur[0] + dy[k];
                    int nx = cur[1] + dx[k];

                    if(ny < 0 || ny >= N || nx < 0 || nx >= N || visit[ny][nx] || map[ny][nx]>size) continue;

                    q.add(new int[]{ny,nx,cur[2] + 1});
                    visit[ny][nx] = true;
                }

            }

            if(!ck) break;
            if(size == eat) {
                size++;
                eat = 0;
            }

        }
        System.out.println(move);


    }
}

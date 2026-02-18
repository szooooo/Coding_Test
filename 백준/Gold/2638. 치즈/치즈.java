import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    static class position {
        int x,y;
        public position(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    static int[][] map;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int cheeseCount = 0;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        map = new int[N][M];

        for(int i= 0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<M;j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==1) {
                    cheeseCount++;
                }
            }
        }
        int answer = 0;
        while(cheeseCount!=0) {
            answer++;
            setCheese(N,M);
        }
        bw.write(answer+"");
        bw.flush();
        bw.close();
        br.close();
    }

    static void setCheese(int N, int M) {
        Queue<position> q = new LinkedList<>();
        int[][] visited = new int[N][M];
        ArrayList<position> removeCheese = new ArrayList<>();
        
        q.add(new position(0, 0));
        visited[0][0] = 1; 

        while(!q.isEmpty()) {
            position cur = q.poll();
            for(int i = 0; i < 4; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if(inSpace(nx, ny, N, M)) {
                    if(map[nx][ny] == 0) { 
                        if(visited[nx][ny] == 0) {
                            visited[nx][ny] = 1;
                            q.add(new position(nx, ny));
                        }
                    } else if(map[nx][ny] == 1) { 
                        visited[nx][ny]++;
                        if(visited[nx][ny] == 2) {
                            removeCheese.add(new position(nx, ny));
                        }
                    }
                }
            }
        }

        
        for(position p : removeCheese) {
            map[p.x][p.y] = 0;
        }
        cheeseCount -= removeCheese.size(); 
    }
    
    static boolean inSpace(int x, int y, int N, int M) {
        return x >= 0 && y >= 0 && x < N && y < M;
    }
}



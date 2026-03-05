import java.util.*;
import java.io.*;

public class Main {
    static int L, R, C;
    static char[][][] map;
    // 상, 하, 좌, 우, 위, 아래 (6방향)
    static int[] dx = {1, -1, 0, 0, 0, 0};
    static int[] dy = {0, 0, 1, -1, 0, 0};
    static int[] dz = {0, 0, 0, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        while (true) {
            String line = br.readLine();
            if (line == null || line.isEmpty()) line = br.readLine();
            
            StringTokenizer st = new StringTokenizer(line);
            L = Integer.parseInt(st.nextToken());
            R = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());

            if (L == 0 && R == 0 && C == 0) break;

            int sz = 0, sy = 0, sx = 0;
            map = new char[L][R][C];

            for (int i = 0; i < L; i++) {
                for (int j = 0; j < R; j++) {
                    String row = br.readLine();
                    for (int k = 0; k < C; k++) {
                        map[i][j][k] = row.charAt(k);
                        if (map[i][j][k] == 'S') {
                            sz = i; sy = j; sx = k;
                        }
                    }
                }
                br.readLine(); // 각 층 사이의 빈 줄 처리
            }

            int result = bfs(sz, sy, sx);
            if (result == -1) {
                System.out.println("Trapped!");
            } else {
                System.out.println("Escaped in " + result + " minute(s).");
            }
        }
    }

    static int bfs(int z, int y, int x) {
        Queue<int[]> q = new LinkedList<>();
        boolean[][][] visited = new boolean[L][R][C];
        
        q.add(new int[]{z, y, x, 0});
        visited[z][y][x] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int cz = curr[0], cy = curr[1], cx = curr[2], dist = curr[3];

            // 현재 위치가 탈출구라면 거리 반환
            if (map[cz][cy][cx] == 'E') return dist;

            for (int i = 0; i < 6; i++) {
                int nz = cz + dz[i];
                int ny = cy + dy[i];
                int nx = cx + dx[i];

                if (nz >= 0 && nz < L && ny >= 0 && ny < R && nx >= 0 && nx < C) {
                    // 방문하지 않았고, 벽('#')이 아니어야 함
                    if (!visited[nz][ny][nx] && map[nz][ny][nx] != '#') {
                        visited[nz][ny][nx] = true;
                        q.add(new int[]{nz, ny, nx, dist + 1});
                    }
                }
            }
        }
        return -1; // 탈출 불가
    }
}
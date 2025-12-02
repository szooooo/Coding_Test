import java.util.*;
import java.io.*;



public class Main {


    private static int H,W;
    private static char[][] map;
    private static boolean[][] visit;
    private static int[] moveR = {-1,1,0,0};
    private static int[] moveC = {0,0,-1,1};


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int T = Integer.parseInt(br.readLine());
        
        StringTokenizer st;
        
        for(int test = 0; test < T;test++) {
            st = new StringTokenizer(br.readLine());
            H = Integer.parseInt(st.nextToken());
            W = Integer.parseInt(st.nextToken());
            map = new char[H][W];
            visit = new boolean[H][W];
            
            String str;
            
            for(int i = 0; i<H; i++) {
                str = br.readLine();
                for(int j = 0; j<W; j++) {
                    map[i][j] = str.charAt(j);
                }
            }
            
            int cnt = 0;
            
            for(int i = 0; i<H;i++) {
                for(int j = 0 ; j<W; j++) {
                    if(map[i][j] == '#' && !visit[i][j]) {
                        cnt++;
                        bfs(i, j);
                    }
                }
            }
            bw.write(String.valueOf(cnt));
            bw.newLine();
        }

        bw.flush();

    }

    private static void bfs(int r, int c) {
        Queue<Node> queue = new LinkedList<>();
        queue.offer(new Node(r,c));
        visit[r][c] = true;

        while(!queue.isEmpty()) {
            Node cur = queue.poll();
            for(int i = 0; i<4; i++) {
                int nextR = cur.r + moveR[i];
                int nextC = cur.c + moveC[i];
                if(nextR < 0 || nextR >= H || nextC < 0 || nextC >= W) continue;
                if(visit[nextR][nextC]) continue;
                if(map[nextR][nextC] == '#') {
                    queue.offer(new Node(nextR, nextC));
                    visit[nextR][nextC] = true;
                }
            }
        }
    }

    private static class Node {
        int r, c;
        public Node(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

}
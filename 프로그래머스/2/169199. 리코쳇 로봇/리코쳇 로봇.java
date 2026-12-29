import java.util.Queue;
import java.util.LinkedList;


class Solution {
    public int solution(String[] board) {
        int answer = 0;
        char[][] c = new char[board.length][board[0].length()];
        int i = 0;
        int startX = 0;
        int startY = 0;
        int endX = 0;
        int endY = 0;
        
        
        for(String s : board) {
            for(int j = 0;j<s.length();j++) {
                c[i][j] = s.charAt(j);
                if(c[i][j] == 'R') {
                    startX = i;
                    startY = j;
                } else if (c[i][j] =='G') {
                    endX = i;
                    endY = j;
                }
            }
            i++;
        }
        answer = bfs(c,startX,startY,endX,endY);
        
        return answer;
    }
    
    public int bfs(char[][] c,int startX, int startY, int endX, int endY) {
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[c.length][c[0].length];
        
        q.add(new int[] {startX, startY,0});
        visited[startX][startY] =true;
        int[] dx = {-1,0,1,0};
        int[] dy = {0,-1,0,1};
        
        while(!q.isEmpty()) {
            int[] current = q.poll();
            
            int x = current[0];
            int y = current[1];
            int count = current[2];
            if(x == endX && y == endY) {
                return count;
            }
            
            for(int i = 0;i<4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                
                if(nx>=c.length  || ny>=c[0].length || nx<0 || ny<0 || c[nx][ny] =='D') continue;
                while(true) {
                    int nextX = nx + dx[i];
                    int nextY = ny + dy[i];
                    
                    if(nextX>=c.length  || nextY>=c[0].length || nextX<0 || nextY<0) break;
                    if(c[nextX][nextY] == 'D' ) break;
                    
                    nx = nextX;
                    ny = nextY;

                }
                if(!visited[nx][ny]) {
                    visited[nx][ny] = true;
                    q.add(new int[]{nx, ny,count +1});
                }
            }
            
        }
        
        return -1;
    }
}
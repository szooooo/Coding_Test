import java.util.Queue;
import java.util.LinkedList;

class Solution {
    
    int min = Integer.MAX_VALUE;

    public int solution(String[] maps) {
        int answer = 0;
        
        char[][] arr = new char[maps.length][maps[0].length()];
        boolean[][] visited = new boolean[maps.length][maps[0].length()];

        int x = 0;
        int y = 0;
        int leverX = 0;
        int leverY = 0;
        int endX=0;
        int endY=0;
        for(int i = 0;i<maps.length;i++) {
            for(int j = 0;j<maps[0].length();j++) {
                arr[i][j] = maps[i].charAt(j);
                if(arr[i][j] == 'S') {
                    x = i;
                    y = j;
                } else if(arr[i][j] == 'E') {
                    endX = i;
                    endY = j;
                } else if(arr[i][j] == 'L') {
                    leverX=i;
                    leverY=j;
                }
            }
        }
        
        int first = bfs(arr, x, y, leverX,leverY);
        int second = bfs(arr, leverX,leverY, endX,endY);
        
        if(first == -1||second ==-1) return -1;
        
        answer = first + second;
        
//         dfs(arr,x,y,leverX,leverY,visited,0);
//         if(min == Integer.MAX_VALUE) return -1;
//         else answer+=min;
//         min = Integer.MAX_VALUE;
//         visited = new boolean[maps.length][maps[0].length()];
//         dfs(arr,leverX,leverY,endX,endY,visited,0);
//         if(min == Integer.MAX_VALUE) return -1;
//         else answer+=min;
        
        return answer;
    }
    
    //dfs ? dp?
    void dfs(char[][] maps, int x, int y, int endX, int endY,
            boolean[][] visited, int count) {
        if(x == endX && y == endY) {
            min = Math.min(min, count);
            return;
        }
        visited[x][y] = true;
        
        int[] dx = {-1,0,1,0};
        int[] dy = {0,-1,0,1};
      
        for(int i = 0;i<4;i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            
            if(nx<0 || ny<0 || nx>=maps.length || ny>=maps[0].length) continue;
            if(visited[nx][ny]) continue;
            if(maps[nx][ny] == 'X') continue;
            
            visited[nx][ny] = true;
            dfs(maps, nx,ny,endX,endY,visited,count+1);
            visited[nx][ny] = false;
            
            
        }
        visited[x][y] = false;
        
        
    }
    
    int bfs(char[][] maps, int startX, int startY, int endX, int endY) {
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[maps.length][maps[0].length];
        
        int[] dx = {-1,0,1,0};
        int[] dy = {0,-1,0,1};
        
        queue.add(new int[]{startX, startY, 0});
        visited[startX][startY] = true;
        
        while(!queue.isEmpty()) {
            int[] current = queue.poll();
            
            int x= current[0];
            int y= current[1];
            int count = current[2];
            
            if(x == endX && y == endY) {
                return count;
            }
            
            for(int i = 0 ; i<4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                
                if(nx<0 || ny<0 || nx>=maps.length || ny>=maps[0].length) continue;
                if(visited[nx][ny]) continue;
                if(maps[nx][ny] == 'X') continue;
                
                visited[nx][ny] = true;
                queue.add(new int[]{nx, ny, count+1});
                
            }
            
        }
        return -1;
    }
    
}
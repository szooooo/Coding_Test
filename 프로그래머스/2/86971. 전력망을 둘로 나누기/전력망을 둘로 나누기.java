import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public int solution(int n, int[][] wires) {
        int answer = Integer.MAX_VALUE;
        
        for(int k = 0;k<wires.length;k++) {
            int[][] arr = new int[n+1][n+1];

            for(int i = 0;i<wires.length;i++) {
                if(k==i) continue;
                for(int j = 0;j<2; j++) {
                    int a = wires[i][0];
                    int b = wires[i][1];
                    arr[a][b] = 1;
                    arr[b][a] = 1;
                }
            }
            int cnt = bfs(arr, k+1);
            int diff = Math.abs(cnt-(n-cnt));
            answer = Math.min(diff, answer);
            System.out.print(cnt+" "+answer+"\n");
        }
        
        
        return answer;
    }
    
    int bfs(int[][] arr, int start) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[arr.length];
        q.add(start);
        int count = 0;
        
        while(!q.isEmpty()) {
            int now = q.poll();
            
            for(int i = 1;i<arr.length;i++) {
                if(arr[now][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    q.add(i);
                    count++;
                }
            }
            
        }
        return count;
    }
}
    

import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public int solution(int n, int[][] wires) {
        int answer = Integer.MAX_VALUE;
        
        
        for(int k = 0; k<wires.length; k++) {
            int[][] inf = new int[n+1][n+1];
            for(int i = 0; i<wires.length;i++) {
                if(i == k) continue;
                int a = wires[i][0];
                int b = wires[i][1];
                inf[a][b] = 1;
                inf[b][a] = 1;
            }
            int cnt = bfs(inf,1);
            int diff = Math.abs(cnt - (n-cnt));
            answer = Math.min(answer, diff);
        }
        
        
        return answer;
    }
    
    int bfs(int[][] arr, int start) {
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[arr.length];
        int count = 0;
        
        queue.offer(start);
        visited[start] = true;
        
        while(!queue.isEmpty()) {
            int now = queue.poll();
            count++;
            
            for(int i = 0;i<arr.length;i++) {
                if(arr[now][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        return count;
    }
}
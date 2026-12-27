import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;

        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(1, 0));
        
        
        List<List<Node>> graph = new ArrayList<>();
        
        for(int i = 0;i<=N;i ++) {
            graph.add(new ArrayList<>());
        }
        
        for(int[] r : road) {
            int a = r[0];
            int b = r[1];
            int cost = r[2];
            
            graph.get(a).add(new Node(b, cost));
            graph.get(b).add(new Node(a, cost));
            
        }
        
        while(!pq.isEmpty()) {
            Node current = pq.poll();
            
            int now = current.num;
            int nowDist = current.cost;
            
            if(nowDist>dist[now]) continue;
            
            for(Node next : graph.get(now)) {
                int newDist = nowDist+next.cost;
                
                if(newDist<dist[next.num]) {
                    dist[next.num] = newDist;
                    pq.offer(new Node(next.num, newDist));
                }
            }
        }
        
        for(int i = 1;i<=N;i++) {
            if(dist[i]<=K) {
                answer++;
            }
        }

        return answer;
    }
}

class Node implements Comparable<Node> {
    int num;
    int cost;
    
    Node(int num, int cost) {
        this.num =num;
        this.cost = cost;
    }
    
    @Override
    public int compareTo(Node o) {
        return this.cost - o.cost;
    }
}
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;


class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;

        int[] dist = new int[N+1];
        PriorityQueue<Node> pq = new PriorityQueue<>();
        List<List<Node>> graph = new ArrayList<>();
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;
        pq.add(new Node(1,0));
        
        for(int i = 0;i<=N; i++) {
            graph.add(new ArrayList<>());
        }
        
        for(int i = 0;i<road.length;i++) {
            int a = road[i][0];
            int b = road[i][1];
            int cost = road[i][2];
            
            graph.get(a).add(new Node(b, cost));
            graph.get(b).add(new Node(a, cost));
        }
        
        while(!pq.isEmpty()) {
            Node current = pq.poll();
            
            int num = current.num;
            int cost = current.cost;
            
            if(cost > dist[num]) continue;
            
            for(Node next : graph.get(num)) {
                int newDist = cost + next.cost;
                if(newDist<dist[next.num]) {
                    dist[next.num] = newDist;
                    pq.add(new Node(next.num, newDist));
                }
            }
            
        }
        
        for(int i = 1; i<=N;i++) {
            if(dist[i] <= K) {
                answer++;
            }
        }
        
        
        return answer;
    }
}

class Node implements Comparable<Node> {
    int num;
    int cost;
    
    public Node(int num, int cost) {
        this.num = num;
        this.cost = cost;
    }
    
    @Override
    public int compareTo(Node other) {
        return this.cost - other.cost;
    }
}
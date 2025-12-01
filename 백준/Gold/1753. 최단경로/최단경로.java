import java.util.*;
import java.io.*;


class Node {
    int end;
    int weight;

    public Node(int end, int weight) {
        this.end = end;
        this.weight = weight;
    }
}

public class Main {

    static int N;
    static ArrayList<Integer>[] list;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        int K = Integer.parseInt(br.readLine());

        boolean[] visit = new boolean[V+1];
        int[] result = new int[V+1];
        List<Node>[] list = new List[V+1];

        for(int i = 1; i<=V; i++) {
            list[i] = new ArrayList<>();
            result[i] = Integer.MAX_VALUE;
        }

        for(int i = 0; i<E; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            list[u].add(new Node(v, w));
        }

        PriorityQueue<Node> queue = new PriorityQueue<>((o1, o2) -> o1.weight - o2.weight);
        result[K] = 0;
        queue.add(new Node(K, 0));

// visit 배열은 사용하지 않거나, 큐에서 꺼낼 때 현재 weight와 result를 비교하여 처리합니다.
// visit 배열 없이 result 값만으로 최적화된 경로를 판별하는 것이 일반적이고 효율적입니다.
        while (!queue.isEmpty()) {
            Node now = queue.poll();

            // 1. 현재 꺼낸 가중치(now.weight)가 이미 저장된 최소 가중치보다 크면 (즉, 이미 더 짧은 경로로 처리했으면) 무시
            if (now.weight > result[now.end]) {
                continue;
            }

            // 2. 인접 노드 순회
            for (Node next : list[now.end]) {
                int newWeight = now.weight + next.weight;

                // 3. 최단 거리 갱신 가능 여부 확인
                if (newWeight < result[next.end]) {
                    result[next.end] = newWeight;
                    // 4. 갱신된 노드를 큐에 추가
                    queue.add(new Node(next.end, newWeight));
                }
            }
        }

        for(int i = 1; i<=V; i++) {
            if(result[i] == Integer.MAX_VALUE) System.out.println("INF");
            else System.out.println(result[i]);
        }

    }


}

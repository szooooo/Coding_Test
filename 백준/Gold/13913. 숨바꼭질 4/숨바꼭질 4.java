import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    static int[] visited = new int[100001];
    static int[] parent = new int[100001];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        Arrays.fill(visited, -1);

        if(N==K) {
            System.out.println(0);
            System.out.println(N);
            return;
        }
        bfs(N, K);
        System.out.println(visited[K]);

        Stack<Integer> stack = new Stack<>();
        int cur = K;

        while(cur != N) {
            stack.push(cur);
            cur = parent[cur];
        }
        stack.push(N);

        StringBuilder sb = new  StringBuilder();
        while(!stack.isEmpty()) {
            sb.append(stack.pop()).append(" ");
        }
        System.out.println(sb);

    }

    /*
    5
    4 6 10
    3 5 8, 5 7 12, 9 11 20


     */

    static void bfs(int start, int end) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] = 0;

        while(!q.isEmpty()) {
            int num = q.poll();

            if(num == end) break;

            int[] nexts = {num-1, num+1,num*2};

            for(int next : nexts) {
                if(next>=0 && next <=100000 && visited[next] == -1) {
                    visited[next] = visited[num]+1;
                    parent[next] = num;
                    q.add(next);
                }
            }

        }




    }
}



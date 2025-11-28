import java.util.*;
import java.io.*;



public class Main {

    static int N;
    static ArrayList<Integer>[] list;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        list = new ArrayList[N+1];

        for (int i = 1; i <= N; i++) {
            list[i] = new ArrayList<>();
        }


        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            list[u].add(v);
            list[v].add(u);
        }
        for (int i = 1; i <= N; i++) {
            Collections.sort(list[i],Collections.reverseOrder());
        }

        bfs(R);
    }
    private static void bfs(int x) {
        Queue<Integer> queue=new LinkedList<>();
        queue.add(x);

        boolean []visited=new boolean[N+1];
        visited[x]=true;

        int cnt=0;

        int[] order=new int[N+1];

        while(!queue.isEmpty()) {

            int q=queue.poll();
            cnt++;
            order[q] = cnt;
            for(int i:list[q]) {
                if(!visited[i]) {
                    visited[i]=true;
                    queue.add(i);
                }
            }
        }

        for(int i=1;i<=N;i++) {
            System.out.println(order[i]);
        }
    }
}